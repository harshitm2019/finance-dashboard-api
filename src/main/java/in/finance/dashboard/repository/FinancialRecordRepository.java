package in.finance.dashboard.repository;

import in.finance.dashboard.entity.FinancialRecord;
import in.finance.dashboard.enums.RecordType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FinancialRecordRepository extends JpaRepository<FinancialRecord,Long> {



    List<FinancialRecord> findByUserEmailAndIsDeletedFalse(String email);

    List<FinancialRecord> findByUserEmailAndTypeAndIsDeletedFalse(String email, RecordType type);

    Double sumByTypeAndUserEmail(RecordType type, String email);



}
