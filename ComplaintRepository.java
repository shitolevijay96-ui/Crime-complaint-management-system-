package com.crime.repository;

import com.crime.model.Complaint;
import java.util.List;
import java.util.Optional;

public interface ComplaintRepository {

    Complaint save(Complaint complaint);

    Optional<Complaint> findById(int complaintId);

    List<Complaint> findAll();

    void updateStatus(int complaintId, String status);

    void deleteById(int complaintId);

}
