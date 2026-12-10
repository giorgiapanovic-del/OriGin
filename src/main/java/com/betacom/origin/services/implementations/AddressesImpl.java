package com.betacom.origin.services.implementations;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.betacom.origin.DTO.input.AddressesReq;
import com.betacom.origin.DTO.output.AddressesRes;
import com.betacom.origin.mapper.AddressesMap;
import com.betacom.origin.models.Addresses;
import com.betacom.origin.models.User;
import com.betacom.origin.repositories.IAddressesRepository;
import com.betacom.origin.repositories.IUserRepository;
import com.betacom.origin.services.interfaces.IAddressesService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AddressesImpl implements IAddressesService {

    private final IAddressesRepository adR;
    private final IUserRepository usR;

    @Transactional
    @Override
    public void create(AddressesReq req) throws Exception {
        log.debug("create {}", req);
        User user = usR.findById(req.getUtente())
                .orElseThrow(() -> new Exception("Utente not found"));

        if (Boolean.TRUE.equals(req.getIsDefault())) {
            resetDefaultAddress(user..getId());
        }

        Addresses ad = new Addresses();
        ad.setUtente(user);
        ad.setStreet(req.getStreet());
        ad.setCity(req.getCity());
        ad.setPostalCode(req.getPostalCode());
        ad.setProvince(req.getProvince());
        ad.setCountry(req.getCountry());
        ad.setIsDefault(req.getIsDefault());
        adR.save(ad);
    }

    @Transactional
    @Override
    public void update(AddressesReq req) throws Exception {
        log.debug("update {}", req);
        Addresses ad = adR.findById(req.getId())
                .orElseThrow(() -> new Exception("Address not found"));

        if (req.getStreet() != null && !req.getStreet().isBlank()) {
            ad.setStreet(req.getStreet());
        }
        if (req.getCity() != null && !req.getCity().isBlank()) {
            ad.setCity(req.getCity());
        }
        if (req.getPostalCode() != null && !req.getPostalCode().isBlank()) {
            ad.setPostalCode(req.getPostalCode());
        }
        if (req.getProvince() != null && !req.getProvince().isBlank()) {
            ad.setProvince(req.getProvince());
        }
        if (req.getCountry() != null && !req.getCountry().isBlank()) {
            ad.setCountry(req.getCountry());
        }
        if (req.getIsDefault() != null) {
            if (Boolean.TRUE.equals(req.getIsDefault())) {
                resetDefaultAddress(ad.getUser().getId());
            }
            ad.setIsDefault(req.getIsDefault());
        }
    }

    @Transactional
    @Override
    public void delete(Integer id) throws Exception {
        log.debug("delete {}", id);
        if (!adR.existsById(id)) {
            throw new Exception("Id not found");
        }
        adR.deleteById(id);
    }

    public List<AddressesRes> listByUserId(Integer userId) throws Exception {
        log.debug("listByUserId {}", userId);
        if (!utR.existsById(userId)) {
            throw new Exception("Utente not found");
        }
        List<Addresses> lA = adR.findAllByUserId(userId);
        return AddressesMap.buildAddressesRes(lA);
    }

    @Override
    public List<AddressesRes> list() {
        log.debug("list");
        List<Addresses> lA = adR.findAll();
        return AddressesMap.buildAddressesRes(lA);
    }

    @Override
    public AddressesRes getById(Integer id) throws Exception {
        log.debug("getById {}", id);
        Addresses ad = adR.findById(id)
                .orElseThrow(() -> new Exception("Address not found"));
        return AddressesMap.buildAddressesRes(ad);
    }

    private void resetDefaultAddress(Integer userId) {
        List<Addresses> userAddresses = adR.findAllByUserId(userId);
        for (Addresses existing : userAddresses) {
            if (Boolean.TRUE.equals(existing.getIsDefault())) {
                existing.setIsDefault(false);
                adR.save(existing);
            }
        }
    }

	@Override
	public List<AddressesRes> listByUserId(String userId) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
}
