package tn.esprit.workify.services.pack;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.workify.DTO.CreatePackDto;
import tn.esprit.workify.entities.pack.Feature;
import tn.esprit.workify.entities.pack.Pack;
import tn.esprit.workify.entities.pack.UserType;
import tn.esprit.workify.repositories.PackRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PackServiceImpl implements IPackService {

    private final PackRepository packRepository;

    @Override
    @Transactional
    public Pack createPack(CreatePackDto dto) {

        Pack pack = Pack.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .duration(dto.getDuration())
                .userType(dto.getUserType())
                .build();


        if (dto.getFeatures() != null && !dto.getFeatures().isEmpty()) {
            List<Feature> features = dto.getFeatures().stream()
                    .map(featureText -> {
                        Feature feature = Feature.builder()
                                .text(featureText)
                                .pack(pack)
                                .build();
                        return feature;
                    })
                    .collect(Collectors.toList());
            pack.setFeatures(features);
        }


        return packRepository.save(pack);
    }

    @Override
    public List<Pack> getAllPacks() {
        return packRepository.findAll();
    }

    @Override
    public Pack getPackById(Integer id) {
        return packRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pack not found with id: " + id));
    }

    @Override
    public List<Pack> getPacksByUserType(UserType userType) {
        return packRepository.findByUserType(userType);
    }

    @Override
    @Transactional
    public Pack updatePack(Integer id, CreatePackDto dto) {
        Pack existing = getPackById(id);


        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());
        existing.setDuration(dto.getDuration());
        existing.setUserType(dto.getUserType());


        if (dto.getFeatures() != null) {

            existing.getFeatures().clear();


            List<Feature> newFeatures = dto.getFeatures().stream()
                    .map(featureText -> Feature.builder()
                            .text(featureText)
                            .pack(existing) //
                            .build())
                    .collect(Collectors.toList());
            existing.getFeatures().addAll(newFeatures);
        }

        return packRepository.save(existing);
    }

    @Override
    @Transactional
    public void deletePack(Integer id) {
        if (!packRepository.existsById(id)) {
            throw new RuntimeException("Pack not found with id: " + id);
        }
        packRepository.deleteById(id);
    }
}