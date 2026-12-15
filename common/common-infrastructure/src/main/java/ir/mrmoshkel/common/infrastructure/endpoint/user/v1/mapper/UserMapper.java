package ir.mrmoshkel.common.infrastructure.endpoint.user.v1.mapper;

import ir.mrmoshkel.common.infrastructure.endpoint.user.v1.dto.UserDto;
import ir.mrmoshkel.common.infrastructure.framework.BaseMapper;
import ir.mrmoshkel.common.infrastructure.persistence.user.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper extends BaseMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserDto toUserDto(UserEntity userEntity);

    UserEntity toUserEntity(UserDto userDto);

}
