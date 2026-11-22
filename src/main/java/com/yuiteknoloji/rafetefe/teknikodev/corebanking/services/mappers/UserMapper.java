package com.yuiteknoloji.rafetefe.teknikodev.corebanking.services.mappers;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.dto.User;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mappings({})
    User entityToApi(UserEntity userEntity);

    @Mappings({
            @Mapping(target="id", ignore = true), @Mapping(target = "version", ignore = true)
    })
    UserEntity apiToEntity(User user);
}
