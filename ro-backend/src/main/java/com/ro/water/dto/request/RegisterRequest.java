package com.ro.water.dto.request;

import com.ro.water.model.UserRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "رقم الهاتف مطلوب")
    @Pattern(regexp = "^\\+964[0-9]{10}$", message = "رقم هاتف عراقي غير صالح")
    private String phone;

    @NotBlank(message = "الاسم مطلوب")
    private String name;

    @NotBlank(message = "Firebase UID مطلوب")
    private String firebaseUid;

    @NotNull(message = "نوع الحساب مطلوب")
    private UserRole role;
}
