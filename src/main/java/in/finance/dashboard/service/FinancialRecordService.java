package in.finance.dashboard.service;

import in.finance.dashboard.dto.RecordDto;
import in.finance.dashboard.entity.FinancialRecord;
import in.finance.dashboard.enums.RecordType;

import java.util.List;

public interface FinancialRecordService {


    FinancialRecord createRecord(RecordDto dto);

    List<FinancialRecord> getAllRecords();

    List<FinancialRecord> getRecordsByType(RecordType type);

    void deleteRecord(Long id);

    Double getTotalIncome();

    Double getTotalExpense();

    Double getNetBalance();
}



