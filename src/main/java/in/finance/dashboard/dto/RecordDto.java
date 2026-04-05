package in.finance.dashboard.dto;

import in.finance.dashboard.enums.RecordType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecordDto {


    private BigDecimal amount;
    private RecordType type;
    private String category;
    private LocalDate date;
    private String notes;


}
