package com.kawkaw.irproject.WS.Converter;

import com.kawkaw.irproject.WS.DTO.IrDetailsDto;
import com.kawkaw.irproject.WS.DTO.IrDto;
import com.kawkaw.irproject.bean.Ir;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class IrConverter {
    @Autowired
    private IrDetailsConverter irDetailsConverter;

    public Ir convert (IrDto irDto){
        Ir entity = new Ir();
        BeanUtils.copyProperties(irDto, entity);
        entity.setIr_details(irDetailsConverter.mapToEntity(irDto.getIr_details()));
        return entity;
    }

    public IrDto convert(Ir irEntity){
        IrDto irDto = new IrDto();
        BeanUtils.copyProperties(irEntity,irDto);
        irDto.setIr_details(irDetailsConverter.mapToDto(irEntity.getIr_details()));
        return irDto;
    }
}
