# Kubernetes Deployment Guide for Spring Cloud Microservices

This guide provides step-by-step instructions for building and deploying the Spring Cloud microservices project on Kubernetes.

## Prerequisites

### Required Tools
- **Java 17+** - For building the application
- **Maven 3.6+** - For dependency management and building
- **Docker** - For containerizing applications
- **Kubernetes cluster** - For deployment (minikube, kind, or cloud provider)
- **kubectl** - For managing Kubernetes resources

### Kubernetes Cluster Options
1. **Local Development:**
   - Minikube: `minikube start`
   - Kind: `kind create cluster`
   - Docker Desktop with Kubernetes enabled

2. **Cloud Providers:**
   - AWS EKS
   - Google GKE
   - Azure AKS
   - DigitalOcean Kubernetes

## Project Architecture

### Microservices Overview
```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   API Gateway   │    │  Eureka Server  │    │ Config Server   │
│   (Port 8080)   │    │  (Port 8761)    │    │  (Port 8888)    │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         └───────────────────────┼───────────────────────┘
                                 │
         ┌───────────────────────┼───────────────────────┐
         │                       │                       │
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│  Auth Service   │    │  Order Service  │    │Delivery Service │
│  (Port 8082)    │    │  (Port 8081)    │    │  (Port 8083)    │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

### Infrastructure Services
- **MySQL** - Primary database
- **PostgreSQL** - Secondary database
- **Redis** - Caching layer
- **Kafka** - Message broker
- **Prometheus** - Metrics collection
- **Grafana** - Metrics visualization
- **Zipkin** - Distributed tracing
- **ELK Stack** - Centralized logging

## Step-by-Step Deployment

### 1. Build the Project

```bash
# Navigate to project root
cd /Users/lebaocuong/spring-cloud-microservices

# Build Maven project
mvn clean install -DskipTests

# Build Docker images
./build-images.sh
```

### 2. Verify Docker Images

```bash
# Check if images were built successfully
docker images | grep -E "(eureka-server|config-server|api-gateway|auth-service|order-service|delivery-service|postgresql-service)"
```

### 3. Deploy to Kubernetes

```bash
# Deploy all services to Kubernetes
./deploy-k8s.sh
```

### 4. Verify Deployment

```bash
# Check all pods are running
kubectl get pods

# Check services
kubectl get services

# Check deployments
kubectl get deployments
```

### 5. Access Services

#### Port Forwarding (for local access)
```bash
# API Gateway
kubectl port-forward service/api-gateway-service 8080:8080

# Eureka Dashboard
kubectl port-forward service/eureka-server-service 8761:8761

# Prometheus
kubectl port-forward service/prometheus-service 9090:9090

# Grafana
kubectl port-forward service/grafana-service 3000:3000

# Zipkin
kubectl port-forward service/zipkin-service 9411:9411
```

#### Service URLs
- **API Gateway**: http://localhost:8080
- **Eureka Dashboard**: http://localhost:8761
- **Prometheus**: http://localhost:9090
- **Grafana**: http://localhost:3000 (admin/admin)
- **Zipkin**: http://localhost:9411

## Manual Deployment Steps

If you prefer to deploy services manually:

### 1. Infrastructure Services
```bash
# Deploy databases
kubectl apply -f k8s/mysql-deployment.yaml
kubectl apply -f k8s/postgresql-database-deployment.yaml
kubectl apply -f k8s/postgresql-service-deployment.yaml

# Deploy caching and messaging
kubectl apply -f k8s/redis-deployment.yaml
kubectl apply -f k8s/kafka-deployment.yaml
```

### 2. Core Services
```bash
# Deploy service discovery and configuration
kubectl apply -f k8s/eureka-server-deployment.yaml
kubectl apply -f k8s/config-server-deployment.yaml

# Deploy API Gateway
kubectl apply -f k8s/api-gateway-deployment.yaml
```

### 3. Business Services
```bash
# Deploy microservices
kubectl apply -f k8s/auth-service-deployment.yaml
kubectl apply -f k8s/order-service-deployment.yaml
kubectl apply -f k8s/delivery-service-deployment.yaml
kubectl apply -f k8s/postgresql-service-deployment.yaml
```

### 4. Monitoring Services
```bash
# Deploy monitoring stack
kubectl apply -f k8s/prometheus-deployment.yaml
kubectl apply -f k8s/grafana-deployment.yaml
kubectl apply -f k8s/zipkin-deployment.yaml
kubectl apply -f k8s/elk-deployment.yaml
```

## Configuration Management

### Environment Variables
Each service uses the following environment variables:

```yaml
env:
- name: SPRING_PROFILES_ACTIVE
  value: "k8s"
- name: EUREKA_CLIENT_SERVICE_URL_DEFAULTZONE
  value: "http://eureka-server-service:8761/eureka/"
- name: SPRING_DATASOURCE_URL
  value: "jdbc:mysql://mysql-service:3306/microservices"
- name: SPRING_KAFKA_BOOTSTRAP_SERVERS
  value: "kafka-service:9092"
```

### ConfigMaps and Secrets
For production deployments, consider using ConfigMaps and Secrets:

```bash
# Create ConfigMap for application properties
kubectl create configmap app-config --from-file=application.yml

# Create Secret for database credentials
kubectl create secret generic db-secret \
  --from-literal=username=admin \
  --from-literal=password=password
```

## Scaling and Auto-scaling

### Horizontal Pod Autoscaler (HPA)
Each service includes HPA configuration:

```yaml
apiVersion: autoscaling/v2
kind: HorizontalPodAutoscaler
metadata:
  name: service-hpa
spec:
  scaleTargetRef:
    apiVersion: apps/v1
    kind: Deployment
    name: service-name
  minReplicas: 2
  maxReplicas: 10
  metrics:
  - type: Resource
    resource:
      name: cpu
      target:
        type: Utilization
        averageUtilization: 70
```

### Manual Scaling
```bash
# Scale a specific service
kubectl scale deployment order-service --replicas=5

# Check current replicas
kubectl get deployment order-service
```

## Monitoring and Observability

### Health Checks
All services include health check endpoints:
- `/actuator/health` - Spring Boot Actuator health endpoint
- `/actuator/info` - Application information
- `/actuator/metrics` - Application metrics

### Logging
- **Centralized Logging**: ELK Stack (Elasticsearch, Logstash, Kibana)
- **Log Aggregation**: All services send logs to Logstash
- **Log Visualization**: Access Kibana at http://localhost:5601

### Metrics
- **Prometheus**: Collects metrics from all services
- **Grafana**: Visualizes metrics with dashboards
- **Custom Metrics**: JVM, HTTP requests, database connections

### Tracing
- **Zipkin**: Distributed tracing for request flows
- **Spring Cloud Sleuth**: Automatic trace correlation
- **Trace Visualization**: Access Zipkin at http://localhost:9411

## Troubleshooting

### Common Issues

#### 1. Pods Not Starting
```bash
# Check pod status
kubectl get pods

# Check pod logs
kubectl logs <pod-name>

# Describe pod for events
kubectl describe pod <pod-name>
```

#### 2. Service Discovery Issues
```bash
# Check Eureka server
kubectl logs -l app=eureka-server

# Check service registration
kubectl get endpoints
```

#### 3. Database Connection Issues
```bash
# Check database pods
kubectl get pods -l app=mysql
kubectl get pods -l app=postgresql

# Check database logs
kubectl logs -l app=mysql
```

#### 4. Network Connectivity
```bash
# Test service connectivity
kubectl exec -it <pod-name> -- curl http://service-name:port/actuator/health
```

### Debugging Commands

```bash
# Get all resources
kubectl get all

# Check events
kubectl get events --sort-by=.metadata.creationTimestamp

# Check resource usage
kubectl top pods
kubectl top nodes

# Check service endpoints
kubectl get endpoints

# Check ingress
kubectl get ingress
```

## Production Considerations

### Security
1. **Network Policies**: Implement network segmentation
2. **RBAC**: Configure role-based access control
3. **Secrets Management**: Use Kubernetes secrets or external secret management
4. **TLS**: Enable TLS for all communications
5. **Image Security**: Scan container images for vulnerabilities

### Performance
1. **Resource Limits**: Set appropriate CPU and memory limits
2. **Node Affinity**: Configure pod placement
3. **Persistent Storage**: Use appropriate storage classes
4. **Load Balancing**: Configure ingress controllers

### High Availability
1. **Multi-Zone Deployment**: Deploy across availability zones
2. **Backup Strategy**: Regular database backups
3. **Disaster Recovery**: Cross-region replication
4. **Monitoring**: Comprehensive alerting

### Backup and Recovery
```bash
# Backup database
kubectl exec -it <mysql-pod> -- mysqldump -u root -p microservices > backup.sql

# Restore database
kubectl exec -i <mysql-pod> -- mysql -u root -p microservices < backup.sql
```

## Cleanup

### Remove All Resources
```bash
# Delete all deployments
kubectl delete deployment --all

# Delete all services
kubectl delete service --all

# Delete all persistent volume claims
kubectl delete pvc --all

# Delete namespace
kubectl delete namespace microservices
```

### Remove Docker Images
```bash
# Remove all project images
docker rmi $(docker images | grep -E "(eureka-server|config-server|api-gateway|auth-service|order-service|delivery-service|postgresql-service)" | awk '{print $3}')
```

## Next Steps

1. **CI/CD Pipeline**: Set up automated build and deployment
2. **Service Mesh**: Consider Istio for advanced traffic management
3. **GitOps**: Implement GitOps workflow with ArgoCD or Flux
4. **Security Scanning**: Integrate security scanning in CI/CD
5. **Performance Testing**: Implement load testing and performance monitoring

## Support

For issues and questions:
1. Check the troubleshooting section above
2. Review Kubernetes logs and events
3. Consult the Spring Cloud documentation
4. Check the project README.md for additional information


