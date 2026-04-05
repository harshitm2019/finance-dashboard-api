package in.finance.dashboard.controller;

import in.finance.dashboard.dto.RecordDto;
import in.finance.dashboard.entity.FinancialRecord;
import in.finance.dashboard.enums.RecordType;
import in.finance.dashboard.service.FinancialRecordService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
public class FinancialRecordController {

    private final FinancialRecordService service;

    FinancialRecordController(FinancialRecordService service) {

        this.service = service;
    }


    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public FinancialRecord createRecord(@RequestBody RecordDto recordDto) {

        return service.createRecord(recordDto);
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping
    public List<FinancialRecord> getAllRecords() {

        return service.getAllRecords();
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/type/{type}")
    public List<FinancialRecord> getByType(@PathVariable RecordType type) {

        return service.getRecordsByType(type);
    }

    @PreAuthorize("hasRole('USER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecord(@PathVariable Long id) {
        service.deleteRecord(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/dashboard/income")
    public Double getTotalIncome() {

        return service.getTotalIncome();
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/dashboard/expense")
    public Double getTotalExpense() {

        return service.getTotalExpense();

    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/dashboard/net-balance")
    public Double getNetBalance() {

        return service.getNetBalance();

    }

}
