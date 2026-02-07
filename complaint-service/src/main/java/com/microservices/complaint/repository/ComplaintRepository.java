package com.microservices.complaint.repository;

import com.microservices.complaint.entity.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    
    List<Complaint> findByPlantId(Long plantId);
    
    List<Complaint> findBySupplierId(Long supplierId);
    
    List<Complaint> findByDeliveryId(Long deliveryId);
    
    List<Complaint> findByComplaintStatus(Complaint.ComplaintStatus complaintStatus);
    
    @Query("SELECT c FROM Complaint c WHERE c.plantId = :plantId AND c.complaintStatus = :status")
    List<Complaint> findByPlantIdAndStatus(@Param("plantId") Long plantId, 
                                          @Param("status") Complaint.ComplaintStatus status);
    
    @Query("SELECT c FROM Complaint c WHERE c.supplierId = :supplierId AND c.complaintStatus = :status")
    List<Complaint> findBySupplierIdAndStatus(@Param("supplierId") Long supplierId, 
                                             @Param("status") Complaint.ComplaintStatus status);
}

