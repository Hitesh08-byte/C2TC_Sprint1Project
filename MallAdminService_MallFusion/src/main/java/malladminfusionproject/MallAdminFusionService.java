package malladminfusionproject;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service   
public class MallAdminFusionService {

    @Autowired
    private MallAdminFusionRepository mallAdminRepository;

    public MallAdminFusion addMallAdmin(MallAdminFusion mallAdmin) {
        return mallAdminRepository.save(mallAdmin);
    }

    public List<MallAdminFusion> getAllMallAdmins() {
        return mallAdminRepository.findAll();
    }

    public MallAdminFusion getMallAdminById(int id) {
        return mallAdminRepository.findById(id).orElse(null);
    }

    public MallAdminFusion updateMallAdmin(MallAdminFusion mallAdmin) {
        return mallAdminRepository.save(mallAdmin);
    }

    public void deleteMallAdmin(int id) {
        mallAdminRepository.deleteById(id);
    }
}
