
package com.betacom.origin.services.implementations;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.betacom.origin.DTO.input.BotanicalItemReq;
import com.betacom.origin.models.Botanicals;
import com.betacom.origin.models.CustomGin;
import com.betacom.origin.models.CustomGinBotanical;
import com.betacom.origin.repositories.IBotanicalsRepository;
import com.betacom.origin.services.interfaces.ICustomGinBotanicalService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomGinBotanicalImpl
        implements ICustomGinBotanicalService {

    private final IBotanicalsRepository botR;

    @Override
    public void updateBotanicals(
            CustomGin customGin,
            List<BotanicalItemReq> botanicals)
            throws Exception {

        log.debug("updateBotanicals {}", botanicals);

        if (botanicals == null || botanicals.isEmpty()
                || botanicals.size() > 5) {
            throw new Exception(
                "Select between 1 and 5 botanicals");
        }

        Set<Integer> botanicalIds = new HashSet<>();
        List<Botanicals> selectedBotanicals = new ArrayList<>();
        
        for (BotanicalItemReq item : botanicals) {

            if (item == null || item.getBotanicalId() == null) {
                throw new Exception("Botanical id is required");
            }

            if (!botanicalIds.add(item.getBotanicalId())) {
                throw new Exception(
                    "Duplicate botanical");
            }

            Botanicals botanical = botR
                    .findById(item.getBotanicalId())
                    .orElseThrow(() ->
                        new Exception("Botanical not found"));

            if (!Boolean.TRUE.equals(
                    botanical.getIsAvailable())) {
                throw new Exception(
                    "Botanical is not available");
            }

            if (item.getIntensity() == null
                    || item.getIntensity() < 1
                    || item.getIntensity() > 5) {
                throw new Exception(
                    "Intensity must be between 1 and 5");
            }

            if (botanical.getExtraPrice() == null
                    || botanical.getExtraPrice().signum() < 0) {
                throw new Exception(
                    "Invalid botanical extra price");
            }

            selectedBotanicals.add(botanical);
        }

        customGin.getBotanicals().removeIf(
            cgb -> !botanicalIds.contains(
                cgb.getBotanical().getId())
        );

        for (int i = 0; i < botanicals.size(); i++) {

            BotanicalItemReq item = botanicals.get(i);
            Botanicals botanical = selectedBotanicals.get(i);

            CustomGinBotanical association =
                customGin.getBotanicals()
                    .stream()
                    .filter(cgb -> cgb.getBotanical().getId()
                        .equals(botanical.getId()))
                    .findFirst()
                    .orElse(null);

            if (association == null) {

                association = new CustomGinBotanical();

                association.setCustomGin(customGin);
                association.setBotanical(botanical);

                customGin.getBotanicals().add(association);
            }

            association.setIntensity(item.getIntensity());

            association.setExtraPriceSnapshot(
                botanical.getExtraPrice());
        }
    }
}
