package com.backnd.backnd.loader;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.backnd.backnd.entity.PSX_PROFILES;
import com.backnd.backnd.repository.PSXProfilesRepository;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

@Component
public class DataLoader implements CommandLineRunner {

    private final PSXProfilesRepository repository;

    public DataLoader(PSXProfilesRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        var rulesResource = new ClassPathResource("rules.csv");
        var scaleResource = new ClassPathResource("scale.csv");

        try (
            BufferedReader rulesReader = new BufferedReader(new InputStreamReader(rulesResource.getInputStream(), StandardCharsets.UTF_8));
            BufferedReader scaleReader = new BufferedReader(new InputStreamReader(scaleResource.getInputStream(), StandardCharsets.UTF_8))
        ) {
            // Skip headers
            rulesReader.readLine();
            scaleReader.readLine();

            String rulesLine, scaleLine;
            long rowNum = 1;

            while ((rulesLine = rulesReader.readLine()) != null && (scaleLine = scaleReader.readLine()) != null) {
                PSX_PROFILES profile = new PSX_PROFILES();

                // Set only required fields
                profile.setProfileId(rowNum);          // profile ID
                profile.setMetatableCsv(rulesLine);    // rules CSV line
                profile.setScaleStringetCsv(scaleLine); // scale CSV line

                // Set all other columns explicitly to null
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
                rowNum++;
            }
        }
    }
}