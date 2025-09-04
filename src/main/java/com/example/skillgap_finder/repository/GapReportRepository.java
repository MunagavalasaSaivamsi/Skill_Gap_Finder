package com.example.skillgap_finder.repository;

import com.example.skillgap_finder.model.GapReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GapReportRepository extends JpaRepository<GapReport, Long> {

}
