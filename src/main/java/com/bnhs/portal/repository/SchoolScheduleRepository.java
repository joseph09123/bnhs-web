package com.bnhs.portal.repository;
import com.bnhs.portal.model.SchoolSchedule;import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;
public interface SchoolScheduleRepository extends JpaRepository<SchoolSchedule,Long>{List<SchoolSchedule> findByPublishedTrueOrderByStartsAtAsc();}
