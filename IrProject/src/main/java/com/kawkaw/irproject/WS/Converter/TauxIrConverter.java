package com.kawkaw.irproject.WS.Converter;

import com.kawkaw.irproject.WS.DTO.TauxIrDto;
import com.kawkaw.irproject.bean.TauxIr;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TauxIrConverter {
    @Autowired
    private   IrDetailsConverter irDetailsConverter;

    public TauxIr convert (TauxIrDto tauxIrDto) {
        TauxIr entity = new TauxIr();
        BeanUtils.copyProperties(tauxIrDto,entity);
        entity.setIr_details(irDetailsConverter.mapToEntity(tauxIrDto.getIr_details()));
        return entity;
    }
    public TauxIrDto convert (TauxIr tauxIrEntity) {
        TauxIrDto dto = new TauxIrDto();
        BeanUtils.copyProperties(tauxIrEntity,dto);
        dto.setIr_details(irDetailsConverter.mapToDto(tauxIrEntity.getIr_details()));
        return dto;
    }

}
