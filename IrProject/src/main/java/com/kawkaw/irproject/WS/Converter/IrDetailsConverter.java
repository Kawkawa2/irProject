package com.kawkaw.irproject.WS.Converter;

import com.kawkaw.irproject.WS.DTO.IrDetailsDto;
import com.kawkaw.irproject.WS.DTO.IrDto;
import com.kawkaw.irproject.WS.DTO.SalarieDto;
import com.kawkaw.irproject.bean.IrDetails;
import com.kawkaw.irproject.dao.IrDetailsDao;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class IrDetailsConverter {
    @Autowired
    private SalarieConverter salarieConverter;
    @Autowired
    private IrConverter irConverter;
    @Autowired
    private TauxIrConverter tauxIrConverter;

    public IrDetails convert(IrDetailsDto irDetailsDto) {
        IrDetails entity = new IrDetails();
        BeanUtils.copyProperties(irDetailsDto, entity);
        entity.setSalarie(salarieConverter.convert(irDetailsDto.getSalarie()));
        entity.setIr(irConverter.convert(irDetailsDto.getIr()));
        entity.setTauxIr(tauxIrConverter.convert(irDetailsDto.getTauxIr()));
        return entity;
    }
    public IrDetailsDto convert(IrDetails irDetailsEntity) {
        IrDetailsDto irDetailsDto = new IrDetailsDto();
        BeanUtils.copyProperties(irDetailsEntity, irDetailsDto);
        irDetailsDto.setIr(irConverter.convert(irDetailsEntity.getIr()));
        irDetailsDto.setSalarie(salarieConverter.convert(irDetailsEntity.getSalarie()));
        irDetailsDto.setTauxIr(tauxIrConverter.convert(irDetailsEntity.getTauxIr()));
        return irDetailsDto;
    }
    public List<IrDetails> mapToEntity(List<IrDetailsDto> irDetailsDtos) {
        List<IrDetails> entities = new ArrayList<>();
        irDetailsDtos.forEach(entity ->entities.add(convert(entity)));
        return entities;
    }
    public List<IrDetailsDto> mapToDto (List<IrDetails> irDetailsEntitie) {
        List<IrDetailsDto> dtos = new ArrayList<>();
        irDetailsEntitie.forEach(dto -> dtos.add(convert(dto)));
        return dtos;


    }

}
