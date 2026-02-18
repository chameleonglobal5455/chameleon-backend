package com.chameleonglobal.chameleonsetcontroller.resource;

import com.chameleonglobal.chameleonsetcontroller.domain.dto.Constants;
import com.chameleonglobal.chameleonsetcontroller.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetcontroller.service.ControllerService;
import com.chameleonglobal.chameleonsetcontroller.service.TwoFactService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/controller/v1")
public class ControllerResource {
    private final Logger logger = LoggerFactory.getLogger(ControllerResource.class);

    private final ControllerService controllerService;
    private final TwoFactService twoFactService;

    public ControllerResource(ControllerService controllerService, TwoFactService twoFactService) {
        this.controllerService = controllerService;
        this.twoFactService = twoFactService;
    }

    @Operation(summary = "Logging on to the system", description = "Returns a default record CompanyUserLogin response based on their params")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Company User found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.CompanyUserLogin.class))),
            @ApiResponse(responseCode = "404", description = "Company User not found"),
            @ApiResponse(responseCode = "400", description = "Invalid params supplied")
    })
    @GetMapping("/login")
    public ResponseEntity<?> login(@RequestParam("company-id") String companyId,
                                   @RequestParam("username") String username,
                                   @RequestParam("password") String password) {
        logger.info("Logging on to the system - companyId: {}, username: {}", companyId, username);

        DefaultRecord.CompanyUserLogin companyUserLogin = controllerService.login(companyId, username, password);

        return ResponseEntity.ok(companyUserLogin);
    }

    @Operation(summary = "Sign up users", description = "Adds a new user to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "User created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.CompanyUser.class))),
            @ApiResponse(responseCode = "400", description = "Invalid user request input data")
    })
    @PostMapping("/sign-up")
    public ResponseEntity<?> signUp(@RequestBody DefaultRecord.CompanyUser companyUser) {
        DefaultRecord.CompanyUser companyUserResponse = controllerService.signUp(companyUser);

        return ResponseEntity.ok(companyUserResponse);
    }

    @Operation(summary = "Forgot user password email for reset", description = "forgotten user password email for reset")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "User password email sent for reset created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.ForgotPassword.class))),
            @ApiResponse(responseCode = "400", description = "Invalid user email password request input data")
    })
    @PostMapping("/forgot-password-email")
    public ResponseEntity<?> forgotPasswordEmail(@RequestBody DefaultRecord.ForgotPassword forgotPassword) {
        DefaultRecord.ForgotPassword companyUserLogin = controllerService.forgotPasswordEmail(forgotPassword);

        return ResponseEntity.ok(companyUserLogin);
    }

    @Operation(summary = "Update user password", description = "Update user password")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Updated user password successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.UpdatePassword.class))),
            @ApiResponse(responseCode = "400", description = "Invalid user password request input data")
    })
    @PostMapping("/update-password")
    public ResponseEntity<?> updatePassword(@RequestBody DefaultRecord.UpdatePassword updatePassword) {
        DefaultRecord.CompanyUserLogin companyUserLogin = controllerService.updatePassword(updatePassword);

        return ResponseEntity.ok(companyUserLogin);
    }

    @Operation(summary = "Send user message", description = "Send user message based on request param")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Sent user message successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.DefaultResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request input data")
    })
    @PostMapping(value = "/two-fact/create")
    public ResponseEntity<DefaultRecord.DefaultResponse> sendSmsMessage(@RequestBody DefaultRecord.TwoFactRequest twoFactRequest) throws Exception {
        DefaultRecord.DefaultResponse defaultResponse = twoFactService.sendMessage(twoFactRequest);

        if (defaultResponse.message().type().equals(Constants.MESSAGE_TYPES.ERROR))
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(defaultResponse);

        return ResponseEntity.status(HttpStatus.CREATED).body(defaultResponse);
    }

    @Operation(summary = "Send user registry code confirmation", description = "Send user registry code confirmation based on request param")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Sent user registry code confirmation message successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.DefaultResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request input data")
    })
    @PostMapping(value = "/two-fact/confirm")
    public ResponseEntity<DefaultRecord.DefaultResponse> confirmTwoFact(@RequestBody DefaultRecord.TwoFactRequest twoFactRequest) throws Exception {
        DefaultRecord.DefaultResponse defaultResponse = twoFactService.confirmRegisterCode(twoFactRequest);

        if (defaultResponse.message().type().equals(Constants.MESSAGE_TYPES.ERROR))
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(defaultResponse);

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(defaultResponse);
    }

    @Operation(summary = "Add contact us", description = "Adds new contact us details to the system based on request param")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Added contactus details successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.ContactUs.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request input data")
    })
    @PostMapping("/contact-us")
    public ResponseEntity<?> contactUs(@RequestBody DefaultRecord.ContactUs contactUs) {
        DefaultRecord.ContactUs contactUsResponse = controllerService.contactUs(contactUs);

        return ResponseEntity.ok(contactUsResponse);
    }

    @Operation(summary = "Get company's list of clients", description = "Returns a list of default record CompanyMaintenance response based on their params")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "clients found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = List.class))),
            @ApiResponse(responseCode = "404", description = "clients not found"),
            @ApiResponse(responseCode = "400", description = "Invalid params supplied")
    })
    @GetMapping("/list-client")
    public ResponseEntity<?> listClient(@RequestParam("company-id") String companyId,
                                        @RequestParam("company-sequence") int companySequence) {
        List<DefaultRecord.CompanyMaintenance> companyMaintenanceResponse = controllerService.listClient(companyId, companySequence);

        return ResponseEntity.ok(companyMaintenanceResponse);
    }

    @Operation(summary = "Add client", description = "Adds new client details to the system based on request param")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Added client details successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.CompanyMaintenance.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request input data")
    })
    @PostMapping("/create-client")
    public ResponseEntity<?> createClient(@RequestBody DefaultRecord.CompanyMaintenance companyMaintenance) {
        DefaultRecord.CompanyMaintenance companyMaintenanceResponse = controllerService.createClient(companyMaintenance);

        return ResponseEntity.ok(companyMaintenanceResponse);
    }

    @Operation(summary = "Update client", description = "Updates client details to the system based on request param")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Updated client details successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.CompanyMaintenance.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request input data")
    })
    @PutMapping("/update-client")
    public ResponseEntity<?> updateClient(@RequestBody DefaultRecord.CompanyMaintenance companyMaintenance) {
        DefaultRecord.CompanyMaintenance companyMaintenanceResponse = controllerService.updateClient(companyMaintenance);

        return ResponseEntity.ok(companyMaintenanceResponse);
    }

    @Operation(summary = "Upload logo", description = "Upload logo on header or footer on the B2B")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Logo added successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.CompanyMaintenance.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request input data")
    })
    @PutMapping("/add-client-logo")
    public ResponseEntity<?> addClientLogo(@RequestParam("company-id") UUID companyId,
                                           @RequestParam("company-sequence") int companySequence,
                                           @RequestParam("logo-type") Constants.LOGO_TYPE logoType,
                                           @RequestPart(value = "fileToUpload") MultipartFile fileToUpload) {
        return ResponseEntity.ok(controllerService.addClientLogo(
                companyId, companySequence, logoType, fileToUpload
        ));
    }

    @Operation(summary = "Delete client", description = "Deletes client details to the system based on request param")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Deleted client details successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Void.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request input data")
    })
    @DeleteMapping("/delete-client")
    public ResponseEntity<?> deleteClient(@RequestBody DefaultRecord.CompanyMaintenance companyMaintenance) {
        controllerService.deleteClient(companyMaintenance);

        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Get company's list of client's user", description = "Returns a list of default record CompanyMaintenance response based on their params")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "client's users found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = List.class))),
            @ApiResponse(responseCode = "404", description = "client's users not found"),
            @ApiResponse(responseCode = "400", description = "Invalid params supplied")
    })
    @GetMapping("/list-client-user")
    public ResponseEntity<?> listClientUser(@RequestParam("company-id") String companyId,
                                            @RequestParam("company-sequence") int companySequence) {
        List<DefaultRecord.CompanyUserMaintenance> companyUserMaintenances = controllerService.listClientUser(companyId, companySequence);

        return ResponseEntity.ok(companyUserMaintenances);
    }

    @Operation(summary = "Add client's user", description = "Adds new client's user details to the system based on request param")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Added client's user details successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.CompanyUserMaintenance.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request input data")
    })
    @PostMapping("/add-client-user")
    public ResponseEntity<?> addClientUser(@RequestParam("company-id") String companyId,
                                           @RequestParam("company-sequence") int companySequence,
                                           @RequestBody DefaultRecord.CompanyUserMaintenance companyUserMaintenance) {
        DefaultRecord.CompanyUserMaintenance companyUserMaintenances = controllerService.addClientUser(companyId, companySequence, companyUserMaintenance);

        return ResponseEntity.ok(companyUserMaintenances);
    }

    @Operation(summary = "Update client's user", description = "Updates client's user details to the system based on request param")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Updated client'user details successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DefaultRecord.CompanyUserMaintenance.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request input data")
    })
    @PutMapping("/update-client-user")
    public ResponseEntity<?> updateClientUser(@RequestParam("company-id") String companyId,
                                              @RequestParam("company-sequence") int companySequence,
                                              @RequestBody DefaultRecord.CompanyUserMaintenance companyUserMaintenance) {
        DefaultRecord.CompanyUserMaintenance companyUserMaintenances = controllerService.updateClientUser(companyId, companySequence, companyUserMaintenance);

        return ResponseEntity.ok(companyUserMaintenances);
    }

    @Operation(summary = "Delete client's user", description = "Deletes client's user details to the system based on request param")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Deleted client's user details successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Void.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request input data")
    })
    @DeleteMapping("/delete-client-user")
    public ResponseEntity<?> deleteClientUser(@RequestParam("company-id") String companyId,
                                              @RequestParam("company-sequence") int companySequence,
                                              @RequestBody DefaultRecord.CompanyUserMaintenance companyUserMaintenance) {
        controllerService.deleteClientUser(companyId, companySequence, companyUserMaintenance);

        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Get company's list of client's white label", description = "Returns a list of default record CompanyMaintenance response based on their params")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "client's white label found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = List.class))),
            @ApiResponse(responseCode = "404", description = "client's white label not found"),
            @ApiResponse(responseCode = "400", description = "Invalid params supplied")
    })
    @GetMapping("/list-client-wl")
    public ResponseEntity<?> listClientWL(@RequestParam("company-id") String companyId,
                                          @RequestParam("company-sequence") int companySequence) {
        List<DefaultRecord.CompanyMaintenance> companyMaintenanceResponse = controllerService.listClientWL(companyId, companySequence);

        return ResponseEntity.ok(companyMaintenanceResponse);
    }


}
