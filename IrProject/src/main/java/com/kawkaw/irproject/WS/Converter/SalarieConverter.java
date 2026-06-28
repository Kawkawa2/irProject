package com.kawkaw.irproject.WS.Converter;

import com.kawkaw.irproject.WS.DTO.SalarieDto;
import com.kawkaw.irproject.bean.Salarie;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SalarieConverter {
    @Autowired
    private  IrDetailsConverter irDetailsConverter;

    public Salarie convert(SalarieDto salarieDto){
        Salarie entity = new Salarie();
        BeanUtils.copyProperties(salarieDto, entity);
        entity.setIr_details(irDetailsConverter.mapToEntity(salarieDto.getIr_details()));
        return entity;
    }
    public SalarieDto convert(Salarie entity){
        SalarieDto dto = new SalarieDto();
        BeanUtils.copyProperties(entity, dto);
        dto.setIr_details(irDetailsConverter.mapToDto(entity.getIr_details()));
        return dto;
    }

}
