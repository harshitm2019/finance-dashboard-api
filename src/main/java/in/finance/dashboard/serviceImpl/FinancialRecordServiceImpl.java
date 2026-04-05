package in.finance.dashboard.serviceImpl;

import in.finance.dashboard.constants.ErrorMessages;
import in.finance.dashboard.dto.RecordDto;
import in.finance.dashboard.entity.FinancialRecord;
import in.finance.dashboard.entity.User;
import in.finance.dashboard.enums.RecordType;
import in.finance.dashboard.exception.ResourceNotFoundException;
import in.finance.dashboard.exception.UnauthorizedException;
import in.finance.dashboard.repository.FinancialRecordRepository;
import in.finance.dashboard.repository.UserRepository;
import in.finance.dashboard.service.FinancialRecordService;
import in.finance.dashboard.util.SecurityUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinancialRecordServiceImpl implements FinancialRecordService {

    private final FinancialRecordRepository repository;
    private final UserRepository userRepository;

    public FinancialRecordServiceImpl(FinancialRecordRepository repository,
                                      UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }


    @Override
    public FinancialRecord createRecord(RecordDto dto) {

        String email = SecurityUtil.getCurrentUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(ErrorMessages.USER_NOT_FOUND));

        FinancialRecord record = new FinancialRecord();
        record.setAmount(dto.getAmount());
        record.setType(dto.getType());
        record.setCategory(dto.getCategory());
        record.setDate(dto.getDate());
        record.setNotes(dto.getNotes());
        record.setUser(user);

        return repository.save(record);
    }


    @Override
    public List<FinancialRecord> getAllRecords() {

        String email = SecurityUtil.getCurrentUserEmail();

        return repository.findByUserEmailAndIsDeletedFalse(email);
    }


    @Override
    public List<FinancialRecord> getRecordsByType(RecordType type) {

        String email = SecurityUtil.getCurrentUserEmail();

        return repository.findByUserEmailAndTypeAndIsDeletedFalse(email, type);
    }


    @Override
    public void deleteRecord(Long id) {

        String email = SecurityUtil.getCurrentUserEmail();

        FinancialRecord record = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(ErrorMessages.USER_NOT_FOUND));


        if (!record.getUser().getEmail().equals(email)) {
            throw new UnauthorizedException(ErrorMessages.ACCESS_DENIED);
        }

        record.setDeleted(true);
        repository.save(record);
    }


    @Override
    public Double getTotalIncome() {

        String email = SecurityUtil.getCurrentUserEmail();

        Double income = repository.sumByTypeAndUserEmail(RecordType.INCOME, email);

        return income != null ? income : 0;
    }

    @Override
    public Double getTotalExpense() {

        String email = SecurityUtil.getCurrentUserEmail();

        Double expense = repository.sumByTypeAndUserEmail(RecordType.EXPENSE, email);

        return expense != null ? expense : 0;
    }

    @Override
    public Double getNetBalance() {

        return getTotalIncome() - getTotalExpense();
    }
}