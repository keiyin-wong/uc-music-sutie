package com.unified.music.api.responsebuilder;

import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataRelatedErrorException;
import com.unified.music.core.dao.mapper.PriceMapper;
import com.unified.music.entities.Renewal;
import com.unified.music.entities.price.Price;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class RenewalResponseBuilder {

    @Autowired
    PriceMapper priceMapper;

    public Renewal build(Renewal renewal) throws Exception {

        if(renewal != null){

            Price renewalPrice = priceMapper.getById(renewal.getRenewalPrice().getId());

            if(renewalPrice != null){
                renewal.setRenewalPrice(renewalPrice);
            }
            else {
                throw new DataRelatedErrorException()
                        .set(ApiException.Metadata.ENTITY_NAME, Renewal.class.getSimpleName())
                        .set(ApiException.Metadata.RELATED_ENTITIES, Arrays.asList(
                                Price.class.getSimpleName()
                        ));
            }

        }

        return renewal;

    }

}
