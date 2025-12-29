package malladminfusionproject;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/malladmin")
public class MallAdminFusionController {

    @Autowired
    private MallAdminFusionService mallAdminService;

    @PostMapping("/add")
    public MallAdminFusion addMallAdmin(@RequestBody MallAdminFusion mallAdmin) {
        return mallAdminService.addMallAdmin(mallAdmin);
    }

    @GetMapping("/all")
    public List<MallAdminFusion> getAllMallAdmins() {
        return mallAdminService.getAllMallAdmins();
    }

    @GetMapping("/{id}")
    public MallAdminFusion getMallAdminById(@PathVariable int id) {
        return mallAdminService.getMallAdminById(id);
    }

    @PutMapping("/update")
    public MallAdminFusion updateMallAdmin(@RequestBody MallAdminFusion mallAdmin) {
        return mallAdminService.updateMallAdmin(mallAdmin);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteMallAdmin(@PathVariable int id) {
        mallAdminService.deleteMallAdmin(id);
        return "Mall Admin deleted successfully";
    }
}
