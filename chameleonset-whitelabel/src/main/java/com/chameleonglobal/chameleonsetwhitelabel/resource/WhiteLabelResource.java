package com.chameleonglobal.chameleonsetwhitelabel.resource;

import com.chameleonglobal.chameleonsetwhitelabel.domain.dto.Constants;
import com.chameleonglobal.chameleonsetwhitelabel.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetwhitelabel.service.MaintenanceService;
import com.chameleonglobal.chameleonsetwhitelabel.service.WhiteLabelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/wl/v1")
public class WhiteLabelResource {

    private final WhiteLabelService whiteLabelService;
    private final MaintenanceService maintenanceService;

    public WhiteLabelResource(WhiteLabelService whiteLabelService, MaintenanceService maintenanceService) {
        this.whiteLabelService = whiteLabelService;
        this.maintenanceService = maintenanceService;
    }

    @Operation(summary = "read whitelabel/company info", description = "Returns a default record Company response based on their parameters")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Company found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.Company.class))),
            @ApiResponse(responseCode = "404", description = "Company not found"),
            @ApiResponse(responseCode = "400", description = "Invalid params supplied")
    })
    @GetMapping("/wl-info")
    public ResponseEntity<DefaultRecord.Company> wlInfo(@RequestParam(value = "hash", required = false) String hash,
                                                        @RequestParam(value = "domain", required = false) String domain,
                                                        @RequestParam(value = "language") Constants.LANGUAGES_CODE language) throws Exception {

        return ResponseEntity.ok().body(whiteLabelService.wlInfo(hash, domain, language));
    }

    @Operation(summary = "read background slider info", description = "Returns a list of background images for sliding feature response based on their parameters")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "background slider info found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = List.class))),
            @ApiResponse(responseCode = "404", description = "background slider info not found"),
            @ApiResponse(responseCode = "400", description = "Invalid params supplied")
    })
    @GetMapping("/background-slider")
    public ResponseEntity<List<DefaultRecord.Slider>> backgroundSlider(@RequestParam(value = "company-id") UUID companyId,
                                                                       @RequestParam(value = "sequence") int sequence) {
        return ResponseEntity.ok().body(maintenanceService.backgroundSlider(companyId, sequence));
    }

    @Operation(summary = "Add a background to slider", description = "Adds a new background to the slider")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Added background slider successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.Slider.class))),
            @ApiResponse(responseCode = "400", description = "Invalid background slider request input data")
    })
    @PostMapping(value = "/background-slider")
    public ResponseEntity<?> registerBackgroundSlider(@RequestParam(value = "company-id") UUID companyId,
                                                      @RequestParam(value = "sequence") int sequence,
                                                      @RequestBody DefaultRecord.Slider slider) {
        return ResponseEntity.ok().body(maintenanceService.registerSlider(companyId, sequence, slider));
    }


    @Operation(summary = "Attach a background to slider", description = "Attach a new background to the slider")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Attached background slider successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.Slider.class))),
            @ApiResponse(responseCode = "400", description = "Invalid background slider request input data")
    })
    @PostMapping(value = "/background-slider/attach")
    public ResponseEntity<?> registerBackgroundSliderAttach(@RequestParam(value = "company-id") UUID companyId,
                                                            @RequestParam(value = "sequence") int sequence,
                                                            @RequestParam(value = "sequence-slider") int sequenceSlider,
                                                            @RequestPart(value = "fileToUpload") MultipartFile fileToUpload) {
        return ResponseEntity.ok().body(maintenanceService.registerBackgroundSliderAttach(companyId, sequence, sequenceSlider, fileToUpload));
    }

    @Operation(summary = "Update backgrounds to slider", description = "Update list of background to the slider")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Updated background slider list successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = List.class))),
            @ApiResponse(responseCode = "400", description = "Invalid background slider request input data")
    })
    @PutMapping("/background-slider")
    public ResponseEntity<List<DefaultRecord.Slider>> updateBackgroundSlider(@RequestParam(value = "company-id") UUID companyId,
                                                                             @RequestParam(value = "sequence") int sequence,
                                                                             @RequestBody List<DefaultRecord.Slider> sliders) {
        return ResponseEntity.ok().body(maintenanceService.updateBackgroundSlider(companyId, sequence, sliders));
    }

    @Operation(summary = "Delete background from slider", description = "delete background from the slider")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Deleted background from slider successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = List.class))),
            @ApiResponse(responseCode = "400", description = "Invalid background slider request input data")
    })
    @DeleteMapping("/background-slider")
    public ResponseEntity<List<DefaultRecord.Slider>> deleteBackgroundSlider(@RequestParam(value = "company-id") UUID companyId,
                                                                             @RequestParam(value = "sequence") int sequence,
                                                                             @RequestParam(value = "sequence-slider") int sequenceSlider) throws Exception {
        maintenanceService.deleteBackgroundSlider(companyId, sequence, sequenceSlider);

        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Update whitelabel/company params", description = "Update params of whitelabel/company record")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Updated params of whitelabel/company successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.Company.class))),
            @ApiResponse(responseCode = "400", description = "Invalid whitelabel/company params request input data")
    })
    @PutMapping("/update-param")
    public ResponseEntity<DefaultRecord.Company> updateWLParam(@RequestParam(value = "company-id") UUID companyId,
                                                               @RequestParam(value = "sequence") int sequence,
                                                               @RequestBody DefaultRecord.UpdateParamWL updateParamWL) throws Exception {
        return ResponseEntity.ok().body(maintenanceService.updateWLParam(companyId, sequence, updateParamWL));
    }

    @Operation(summary = "Reload WL Info", description = "Reload all White Label Parans")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Reload successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.Company.class))),
            @ApiResponse(responseCode = "400", description = "Invalid company params request input data")
    })
    @PutMapping("/reload-wl-info")
    public ResponseEntity<?> reloadWLInfo(@RequestParam(value = "company-id") UUID companyId) throws Exception {
        return ResponseEntity.ok().body(maintenanceService.reloadWLInfo(companyId));
    }

}
