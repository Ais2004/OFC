//package com.backnd.backnd.controller;
//
//import org.springframework.web.bind.annotation.*;
//import com.backnd.backnd.dto.RuleStrengthDto;
//import com.backnd.backnd.entity.PSX_PROFILES;
//import com.backnd.backnd.repository.PSXProfilesRepository;
//
//import java.io.BufferedReader;
//import java.io.InputStreamReader;
//import java.nio.charset.StandardCharsets;
//import java.util.*;
//import org.springframework.core.io.ClassPathResource;
//
//@RestController
//@CrossOrigin(origins = "http://localhost:4200") // Allows Angular frontend
//@RequestMapping("/api/profiles")
//public class ProfilesController {
//
//    private final PSXProfilesRepository repository;
//
//    public ProfilesController(PSXProfilesRepository repository) {
//        this.repository = repository;
//    }
//
//    @PostMapping("/update-rules")
//    public List<PSX_PROFILES> updateMultipleProfiles(@RequestBody List<RuleStrengthDto> rules) {
//        List<PSX_PROFILES> updatedProfiles = new ArrayList<>();
//
//        try {
//            // 1. Delete all records
//            repository.deleteAll();
//
//            // 2. Collect requested profileIds
//            Set<Long> requestedIds = new HashSet<>();
//            for (RuleStrengthDto dto : rules) {
//                if (dto.getProfileId() != null) {
//                    requestedIds.add(dto.getProfileId());
//                }
//            }
//
//            // 3. Read CSVs and load only requested rows
//            var rulesResource = new ClassPathResource("rules.csv");
//            var scaleResource = new ClassPathResource("scale.csv");
//
//            try (
//                BufferedReader rulesReader = new BufferedReader(new InputStreamReader(rulesResource.getInputStream(), StandardCharsets.UTF_8));
//                BufferedReader scaleReader = new BufferedReader(new InputStreamReader(scaleResource.getInputStream(), StandardCharsets.UTF_8))
//            ) {
//                // skip headers
//                rulesReader.readLine();
//                scaleReader.readLine();
//
//                String rulesLine, scaleLine;
//                long rowNum = 1;
//
//                while ((rulesLine = rulesReader.readLine()) != null && (scaleLine = scaleReader.readLine()) != null) {
//                    if (requestedIds.contains(rowNum)) {
//                        PSX_PROFILES profile = new PSX_PROFILES();
//                        profile.setMetatable_csv(rulesLine);
//                        profile.setScale_stringet_csv(scaleLine);
//
//                        // update strength if applicable
//                        for (RuleStrengthDto dto : rules) {
//                            if (dto.getProfileId() != null && dto.getProfileId() == rowNum) {
//                                String oldScale = profile.getScale_stringet_csv();
//                                if (oldScale != null && !oldScale.isEmpty()) {
//                                    String updatedScale = oldScale.replaceAll(">=,\\d+;", ">=," + dto.getStrength() + ";");
//                                    profile.setScale_stringet_csv(updatedScale);
//                                }
//                            }
//                        }
//
//                        repository.save(profile);
//                        updatedProfiles.add(profile);
//                    }
//                    rowNum++;
//                }
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return updatedProfiles;
//    }
//}

package com.backnd.backnd.controller;

import org.springframework.web.bind.annotation.*;
import com.backnd.backnd.dto.RuleStrengthDto;
import com.backnd.backnd.entity.PSX_PROFILES;
import com.backnd.backnd.repository.PSXProfilesRepository;
import org.springframework.core.io.ClassPathResource;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/profiles")
public class ProfilesController {

    private final PSXProfilesRepository repository;

    public ProfilesController(PSXProfilesRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/update-rules")
    public List<PSX_PROFILES> updateMultipleProfiles(@RequestBody List<RuleStrengthDto> rules) {
        List<PSX_PROFILES> updatedProfiles = new ArrayList<>();

        try {
            // Delete all existing records
            repository.deleteAll();

            // Collect requested profileIds
            Set<Long> requestedIds = new HashSet<>();
            for (RuleStrengthDto dto : rules) {
                if (dto.getProfileId() != null) requestedIds.add(dto.getProfileId());
            }

            // Load CSVs and insert only requested profiles
            var rulesResource = new ClassPathResource("rules.csv");
            var scaleResource = new ClassPathResource("scale.csv");

            try (
                BufferedReader rulesReader = new BufferedReader(new InputStreamReader(rulesResource.getInputStream(), StandardCharsets.UTF_8));
                BufferedReader scaleReader = new BufferedReader(new InputStreamReader(scaleResource.getInputStream(), StandardCharsets.UTF_8))
            ) {
                rulesReader.readLine(); // skip header
                scaleReader.readLine(); // skip header

                String rulesLine, scaleLine;
                long rowNum = 1;

                while ((rulesLine = rulesReader.readLine()) != null && (scaleLine = scaleReader.readLine()) != null) {
                    if (requestedIds.contains(rowNum)) {
                        PSX_PROFILES profile = new PSX_PROFILES();
                        profile.setProfileId(rowNum); // use CSV/request ID
                        profile.setMetatableCsv(rulesLine);
                        profile.setScaleStringetCsv(scaleLine);

                        // All other columns set to null
                        profile.setLchgtime(null);
                        profile.setActive(null);
                        profile.setApprovalTs(null);
                        profile.setChecker(null);
                        profile.setApproved(null);
                        profile.setIsDeletedBy(null);
                        profile.setIsRelational(null);
                        profile.setMaker(null);
                        profile.setProfileDesc(null);
                        profile.setProfileName(null);
                        profile.setRankingCsv(null);
                        profile.setRemarks(null);
                        profile.setResidualParameters(null);
                        profile.setTenantId(null);
                        profile.setWeightagesCsv(null);

                        repository.save(profile);
                        updatedProfiles.add(profile);
                    }
                    rowNum++;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return updatedProfiles;
    }
}