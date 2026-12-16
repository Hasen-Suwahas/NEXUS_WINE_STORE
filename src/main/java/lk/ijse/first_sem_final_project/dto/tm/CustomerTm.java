package lk.ijse.first_sem_final_project.dto.tm;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


//getter,setter,tostring
//constractor hdnw
//defolt constractar




@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerTm {
    private Long customerId;
    private String customerName;
    private String phone;
    private String email;
    private String address;
}
