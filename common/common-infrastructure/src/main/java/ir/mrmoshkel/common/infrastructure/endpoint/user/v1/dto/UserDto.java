package ir.mrmoshkel.common.infrastructure.endpoint.user.v1.dto;

import ir.mrmoshkel.common.infrastructure.validation.OnCreate;
import ir.mrmoshkel.common.infrastructure.validation.OnUpdate;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    @NotNull(groups = {OnCreate.class, OnUpdate.class}, message = "otragh.endpoint.validation.input_data_can_not_be_null")
    private String firstName;
    @NotNull(groups = {OnCreate.class, OnUpdate.class}, message = "otragh.endpoint.validation.input_data_can_not_be_null")
    private String lastName;
    @NotNull(groups = {OnCreate.class, OnUpdate.class}, message = "otragh.endpoint.validation.input_data_can_not_be_null")
    private String username;
    @NotNull(groups = {OnCreate.class, OnUpdate.class}, message = "otragh.endpoint.validation.input_data_can_not_be_null")
    private String password;
    private String email;
    @NotNull(groups = {OnCreate.class, OnUpdate.class}, message = "otragh.endpoint.validation.input_data_can_not_be_null")
    private String phoneNumber;
}
