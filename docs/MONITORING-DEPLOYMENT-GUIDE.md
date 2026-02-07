# Microservices Monitoring & Observability Deployment Guide

This guide covers the complete deployment of the Spring Cloud Microservices architecture with distributed tracing, centralized logging, and comprehensive monitoring.

## 🏗️ Architecture Overview

The monitoring stack includes:

- **Distributed Tracing**: Spring Cloud Sleuth + Zipkin
- **Centralized Logging**: ELK Stack (Elasticsearch, Logstash, Kibana) + Filebeat
- **Metrics & Monitoring**: Prometheus + Grafana
- **Alerting**: Alertmanager

## 📋 Prerequisites

- Docker and Docker Compose
- Java 21+
- Maven 3.8+
- (Optional) Kubernetes cluster with kubectl

## 🚀 Quick Start

### Option 1: Docker Compose (Recommended for Development)

```bash
# Clone the repository
git clone <repository-url>
cd spring-cloud-microservices

# Deploy everything with monitoring
./deploy-with-monitoring.sh
```

### Option 2: Kubernetes

```bash
# Deploy with Kubernetes
./deploy-with-monitoring.sh k8s
```

## 🔧 Manual Deployment Steps

### 1. Infrastructure Services

```bash
# Start databases and message brokers
docker-compose up -d mysql postgresql redis zookeeper kafka
```

### 2. Monitoring Stack

```bash
# Start monitoring services
docker-compose up -d prometheus grafana zipkin elasticsearch kibana logstash filebeat alertmanager
```

### 3. Microservices

```bash
# Start microservices
docker-compose up -d eureka-server config-server api-gateway auth-service order-service delivery-service complaint-service email-service file-service return-goods-service postgresql-service frontend-service
```

## 📊 Monitoring Stack Components

### Prometheus
- **URL**: http://localhost:9090
- **Purpose**: Metrics collection and storage
- **Configuration**: `monitoring/prometheus.yml`

### Grafana
- **URL**: http://localhost:3000
- **Credentials**: admin/admin
- **Purpose**: Metrics visualization and dashboards
- **Pre-configured**: Microservices dashboard with key metrics

### Zipkin
- **URL**: http://localhost:9411
- **Purpose**: Distributed tracing visualization
- **Features**: Trace analysis, dependency mapping, performance insights

### Elasticsearch + Kibana
- **Elasticsearch**: http://localhost:9200
- **Kibana**: http://localhost:5601
- **Purpose**: Centralized log storage and analysis
- **Features**: Log aggregation, search, visualization

### Alertmanager
- **URL**: http://localhost:9093
- **Purpose**: Alert management and routing
- **Configuration**: `monitoring/alertmanager.yml`

## 🔍 Key Features

### Distributed Tracing
- **Spring Cloud Sleuth**: Automatic trace ID and span ID generation
- **Zipkin Integration**: Trace visualization and analysis
- **Log Correlation**: Trace IDs included in all log messages

### Centralized Logging
- **Structured Logs**: JSON format with trace correlation
- **Log Aggregation**: All service logs in one place
- **Search & Analysis**: Full-text search across all logs
- **Real-time Monitoring**: Live log streaming

### Metrics & Monitoring
- **Application Metrics**: JVM, HTTP requests, database connections
- **Infrastructure Metrics**: CPU, memory, disk usage
- **Custom Metrics**: Business-specific KPIs
- **Alerting**: Proactive issue detection

## 📈 Monitoring Dashboards

### Grafana Dashboards
1. **Service Health**: Overall system status
2. **Request Rate**: Traffic patterns
3. **Response Time**: Performance metrics
4. **Error Rate**: Error tracking
5. **JVM Metrics**: Memory and GC monitoring
6. **Infrastructure**: System resource usage

### Kibana Dashboards
1. **Log Analysis**: Error patterns and trends
2. **Trace Correlation**: Log-trace relationships
3. **Performance**: Response time analysis
4. **Security**: Authentication and authorization logs

## 🚨 Alerting Rules

### Critical Alerts
- Service down
- Database connection failure
- High error rate (>10%)
- Memory usage >80%
- CPU usage >80%

### Warning Alerts
- High response time (>2s 95th percentile)
- Disk space >85%
- Slow database queries
- Unusual traffic patterns

## 🔧 Configuration

### Service Configuration
Each microservice includes:
- **Tracing**: Zipkin endpoint configuration
- **Metrics**: Prometheus metrics exposure
- **Logging**: Structured logging with trace IDs
- **Health Checks**: Actuator endpoints

### Log Patterns
All services use consistent log patterns:
```
%d{yyyy-MM-dd HH:mm:ss} [%X{traceId:-},%X{spanId:-}] - %msg%n
```

### Metrics Endpoints
- **Prometheus**: `/actuator/prometheus`
- **Health**: `/actuator/health`
- **Info**: `/actuator/info`

## 🐛 Troubleshooting

### Common Issues

1. **Services not starting**
   ```bash
   docker-compose logs -f [service-name]
   ```

2. **Metrics not appearing**
   - Check Prometheus targets: http://localhost:9090/targets
   - Verify service health endpoints

3. **Logs not appearing in Kibana**
   - Check Elasticsearch: http://localhost:9200
   - Verify Filebeat configuration

4. **Traces not showing in Zipkin**
   - Check service tracing configuration
   - Verify Zipkin connectivity

### Health Checks

```bash
# Check all services
docker-compose ps

# Check specific service logs
docker-compose logs -f [service-name]

# Check service health
curl http://localhost:8080/actuator/health
```

## 📚 Service URLs

| Service | URL | Purpose |
|---------|-----|---------|
| Frontend | http://localhost:3000 | Web application |
| API Gateway | http://localhost:8080 | API routing |
| Eureka | http://localhost:8761 | Service discovery |
| Prometheus | http://localhost:9090 | Metrics |
| Grafana | http://localhost:3000 | Dashboards |
| Zipkin | http://localhost:9411 | Tracing |
| Kibana | http://localhost:5601 | Log analysis |
| Alertmanager | http://localhost:9093 | Alerts |

## 🔄 Maintenance

### Regular Tasks
1. **Monitor disk usage** for Elasticsearch and Prometheus
2. **Review alert rules** and adjust thresholds
3. **Update dashboards** with new metrics
4. **Clean old logs** and metrics data

### Backup
- **Elasticsearch**: Backup indices regularly
- **Prometheus**: Backup time-series data
- **Grafana**: Export dashboard configurations

## 🚀 Production Considerations

### Scaling
- **Horizontal scaling**: Multiple instances of each service
- **Load balancing**: Distribute traffic across instances
- **Resource limits**: Set appropriate CPU/memory limits

### Security
- **Authentication**: Secure monitoring endpoints
- **TLS**: Encrypt communication between services
- **Access control**: Limit access to monitoring tools

### Performance
- **Resource allocation**: Adequate resources for monitoring stack
- **Data retention**: Configure appropriate retention policies
- **Sampling**: Adjust trace sampling rates for production

## 📖 Additional Resources

- [Spring Cloud Sleuth Documentation](https://spring.io/projects/spring-cloud-sleuth)
- [Prometheus Documentation](https://prometheus.io/docs/)
- [Grafana Documentation](https://grafana.com/docs/)
- [Zipkin Documentation](https://zipkin.io/)
- [ELK Stack Documentation](https://www.elastic.co/guide/)

## 🤝 Support

For issues and questions:
1. Check the troubleshooting section
2. Review service logs
3. Check monitoring dashboards
4. Create an issue in the repository
