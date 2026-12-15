package ir.mrmoshkel.common.infrastructure.endpoint.user.v1.dto;

import ir.mrmoshkel.common.infrastructure.validation.OnCreate;
import ir.mrmoshkel.common.infrastructure.validation.OnUpdate;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    @NotNull(groups = {OnCreate.class, OnUpdate.class}, message = "otragh.endpoint.validation.input_data_can_not_be_null")
    @Size(max = 255, message = "otragh.endpoint.validation.input_data_size_is_invalid")
    private String firstName;
    @NotNull(groups = {OnCreate.class, OnUpdate.class}, message = "otragh.endpoint.validation.input_data_can_not_be_null")
    @Size(max = 255, message = "otragh.endpoint.validation.input_data_size_is_invalid")
    private String lastName;
    @NotNull(groups = {OnCreate.class, OnUpdate.class}, message = "otragh.endpoint.validation.input_data_can_not_be_null")
    @Size(min = 3, max = 64, message = "otragh.endpoint.validation.input_data_size_is_invalid")
    @Pattern(regexp = "^[a-zA-Z0-9._-]+$", message = "otragh.endpoint.validation.username_does_not_acceptable")
    private String username;
    @NotNull(groups = {OnCreate.class, OnUpdate.class}, message = "otragh.endpoint.validation.input_data_can_not_be_null")
    @Size(max = 255, message = "otragh.endpoint.validation.input_data_size_is_invalid")
    private String password;
    @Email
    @Size(max = 255, message = "otragh.endpoint.validation.input_data_size_is_invalid")
    private String email;
    @NotNull(groups = {OnCreate.class, OnUpdate.class}, message = "otragh.endpoint.validation.input_data_can_not_be_null")
    @Size(max = 255, message = "otragh.endpoint.validation.input_data_size_is_invalid")
    @Pattern(regexp = "^(?:09|\\+989)\\d{9}$", message = "otragh.endpoint.validation.phone_number_is_invalid")
    private String phoneNumber;
}
