package com.chameleonglobal.chameleonsetintoneclicket.service;

import com.chameleonglobal.chameleonsetintoneclicket.domain.dto.Constants;
import com.chameleonglobal.chameleonsetintoneclicket.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetintoneclicket.repository.CompanyintegratorCinRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.*;
import java.util.concurrent.Callable;

@Slf4j
public class OneCicketProductThread extends RequestTools implements Runnable, Callable<List<DefaultRecord.Product>> {

    private String urlProduct;
    private List<DefaultRecord.Product> products;
    private Map<String, DefaultRecord.ListOneclicketCategories> mapCategories;

    public OneCicketProductThread(CompanyintegratorCinRepository companyintegratorCinRepository, String urlProduct, String companyId,
                                  DefaultRecord.ConnectionParameters connectionParameters, RestTemplate restTemplate,
                                  Map<String, DefaultRecord.ListOneclicketCategories> mapCategories) {
        super(companyintegratorCinRepository);
        super.setCompanyId(companyId);
        super.setConnectionParameters(connectionParameters);
        super.setRestTemplate(restTemplate);
        this.products = new ArrayList<>();
        this.urlProduct = urlProduct;
        this.mapCategories = mapCategories;
    }

    @Override
    public void run() {
        if (mapCategories == null)
            this.mapCategories = new HashMap<>();

        ResponseEntity<DefaultRecord.ListProductResponseOneClicket> responseProductAPI = null;
        HttpHeaders headers = null;
        try {
            headers = buildHttpHeader();

            log.info("Call thread - urlProduct: {}", this.urlProduct);

            try {
                responseProductAPI = makeRequest(urlProduct,
                        headers,
                        DefaultRecord.ListProductResponseOneClicket.class,
                        HttpMethod.GET);
            } catch (Exception e) {
                log.error("Error in call thread - urlProduct: {}", this.urlProduct, e);
            }

            if (responseProductAPI != null && responseProductAPI.getStatusCode().is2xxSuccessful() &&
                    responseProductAPI.getBody() != null &&
                    responseProductAPI.getBody().data() != null &&
                    !responseProductAPI.getBody().data().isEmpty()) {
                List<DefaultRecord.ProductResponseOneClicket> responseProductOneClickets = responseProductAPI.getBody().data();

                responseProductOneClickets.forEach(productResponseOneClicket -> {
                    if (productResponseOneClicket.versions() != null && !productResponseOneClicket.versions().isEmpty()) {
                        List<DefaultRecord.TicketCategory> categorySport = null;
                        DefaultRecord.Venue stadium = null;
                        if (productResponseOneClicket.category_id() != null) {
                            try {
                                if (productResponseOneClicket.stadium_id() != null) {
                                    log.info("Search stadium {}", productResponseOneClicket.stadium_id());
                                    stadium = stadium(Long.valueOf(productResponseOneClicket.stadium_id()));
                                }

                                if (productResponseOneClicket.category_id() != null) {
                                    categorySport = categoriesById(productResponseOneClicket.category_id());
                                }
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        }

                        products.add(factoryProduct(productResponseOneClicket, categorySport, stadium));
                    }
                });
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<DefaultRecord.Product> call() throws Exception {
        run();
        if (products != null && !products.isEmpty()) {
            return products;
        }
        return null;
    }

    private String removeDateFromEvent(String event) {
        // Regex to match common date formats:
        // - "YYYY-MM-DD HH:MM:SS" (e.g., "2025-08-02 21:00:00")
        // - "D(D) Mon YYYY" (e.g., "1 Aug 2025" or "3 Aug 2025")
        String regex = "\\s*-\\s*(\\d{4}-\\d{2}-\\d{2}\\s*\\d{2}:\\d{2}:\\d{2}|\\d{1,2}\\s+[A-Za-z]{3}\\s+\\d{4})$";
        String regex2= "\\s*,\\s*\\d{1,2}\\s+[A-Za-z]{3}\\s+\\d{4}$";

        // Remove the date part and trim any extra spaces
        return event.replaceAll(regex, "").replaceAll(regex2, "").trim();
    }

    private DefaultRecord.Product factoryProduct(DefaultRecord.ProductResponseOneClicket productResponseOneClicket, List<DefaultRecord.TicketCategory> categories, DefaultRecord.Venue stadium) {
        return new DefaultRecord.Product(
                Integer.parseInt(productResponseOneClicket.id()),
                removeDateFromEvent(productResponseOneClicket.name()),
                productResponseOneClicket.category_name(),
                null,
                factoryMatch(productResponseOneClicket),
                productResponseOneClicket.description(),
                buildNotes(),
                null,
                null,
                null,
                1,
                99,
                getVenueIdFromOneClicket(productResponseOneClicket),
                factoryCategory(categories),
                factoryImage((stadium != null && !CollectionUtils.isEmpty(stadium.images()) ? stadium.images().getFirst().path() : productResponseOneClicket.image_src())));
    }

    private String buildNotes() {
        return "<p><strong>SEATING ARRANGEMENTS<br /><br />Regular seating in pairs</strong></p>\n" +
                "<p>Seats will come in pairs guaranteed (Two together).</p>\n" +
                "<p><strong>Seating three together or more</strong></p>\n" +
                "<p>When you need three tickets or more we'll do our best to seat you together; however, we cannot guarantee it. If you MUST sit together, kindly check availability with our customer service team, by phone or e-mail. In most cases we will be able to confirm a specific request or offer an alternative solution.</p>\n" +
                "<p><strong>Single tickets</strong></p>\n" +
                "<p>We sometimes offer tickets that are specifically categorized as \"single\".</p>\n" +
                "<p>These tickets are usually cheaper, but they are what they are &ndash; single. If you buy two \"Single\" tickets you will not seat together.</p>\n" +
                "<p><strong>Group seating</strong></p>\n" +
                "<p>For 8 tickets or more kindly check the availability for group seating and the price with our customer service team, by phone or e-mail. If the ticket category and the quantity you need is available &ndash; you can go ahead and place the order without contacting our Team, but please remember, that mainly we can secure seating in pairs.</p>\n" +
                "<h4>Please note</h4>\n" +
                "<p>The information above about the seating arrangements is generic and in general may not match the exact description of the ticket you&rsquo;ve chosen. When available, we upload the relevant seating chart or venue map.</p>\n" +
                "<p>Please consult it when rechecking the ticket categories for this event.<br /><br /><strong>TICKET DELIVERY</strong></p>\n" +
                "<p>One or more delivery options are available according to Event Organizer policy.</p>\n" +
                "<p>When only one delivery option is available, at page 1 of the order form you get a short description and delivery fee (if there is one) together with the summary of your purchase.</p>\n" +
                "<p>When two or more delivery options are available, at page 1 of the order form you get a summary of your order. At page 2 of the order form we will specify the delivery options &amp; fees for you to choose from.</p>\n" +
                "<p>The delivery fee (valid only for paper tickets or season cards) will be charged once per event and not once per order.</p>\n" +
                "<p>There is always a delivery option we can provide for !</p>\n" +
                "<h4>Etickets</h4>\n" +
                "<p>Tickets will be delivered as etickets to your email address in the week of the event or once they are released by the event organizer. These e-tickets will need to be printed out on a paper to access the event venue. In some countries (i.e. Italy) tickets might be printed with name and surname of the ticket purchaser: no worries about that. Together with the original tickets you will receive transfer tickets with name and surname of the person attending the event.</p>\n" +
                "<p>Do not forget to print all the documents you will receive by email.</p>\n" +
                "<h4>Paper tickets</h4>\n" +
                "<h5>Hotel delivery</h5>\n" +
                "<p>Delivery will be done to clients hotel. Please provide for the following information when place the order:</p>\n" +
                "<ul>\n" +
                "<li>Hotel name and address</li>\n" +
                "<li>Lead booking name and check in date</li>\n" +
                "<li>Booking confirmation number if available</li>\n" +
                "<li>Telephone number of client in case of emergencies</li>\n" +
                "</ul>\n" +
                "<p>The lead booking name must correctly appear to secure delivery on time.</p>\n" +
                "<p>In most cases tickets are left to hotel during the night before the event day to avoid traffic problems.</p>\n" +
                "<h4>What If I do not have hotel details yet?</h4>\n" +
                "<p>You are most welcome to place your order and submit the hotel details at a later stage. In order to ensure proper delivery this must be done two weeks prior to the event.</p>\n" +
                "<p>Please pay attention: It is very important to inform your hotel that you are expecting an envelope. The hotel reception must receive the delivery and sign for it.</p>\n" +
                "<ul>\n" +
                "<li>Make sure the hotel is willing to sign and keep the envelope for you.</li>\n" +
                "<li>Make sure our sales team knows under which name the room has been booked.</li>\n" +
                "<li>Do not mention it is an envelope containing tickets in order to avoid potential theft.</li>\n" +
                "</ul>\n" +
                "<h5>Collection point</h5>\n" +
                "<p>If client does not provide for a hotel booking we can secure a ticket collection at the venue or a nearby spot approx. from 2 hours before the event takes place.</p>\n" +
                "<p>Pick-up instructions will be sent by e-mail together with the itinerary to reach the collection point.</p>\n" +
                "<h4>Member cards or season cards</h4>\n" +
                "<p>For some particular event, member cards or season cards might be delivered as well.</p>\n" +
                "<p>These cards are used for other future events, therefore we need the cards to be returned after the event. In order to arrange the delivery on time, we will require the following information when place the order:</p>\n" +
                "<p>&nbsp;</p>\n" +
                "<ul>\n" +
                "<li>Hotel name and address</li>\n" +
                "<li>Lead booking name and check in date</li>\n" +
                "<li>Booking confirmation number if available</li>\n" +
                "<li>Telephone number of client in case of emergencies</li>\n" +
                "</ul>\n" +
                "<p>The lead booking name must correctly appear to secure delivery on time.</p>\n" +
                "<p>In most cases cards are left to hotel during the night before the event day to avoid traffic problems</p>\n" +
                "<p>After the event, the member/season cards MUST be returned as soon as possible. Depending on the delivery address, client will be informed how to return the cards to the hotels reception or to send back the cards with a provided return envelope. Full instructions will be included together with the cards or even when the order is placed to correctly inform the client how to behave immediately after the event took place.</p>\n" +
                "<p>If for any reason the clients are unable to return the cards (lost or brought home as souvenir)&nbsp;<strong>an extra costs for replacement of cards or market value prices of the matches uploaded and valid on the cards will be applied.</strong></p>\n" +
                "<h4>Mobile tickets</h4>\n" +
                "<p>Mobile tickets need to be opened on a smartphone, ONE ticket per smartphone. A file by email will be sent. This must be opened on a smartphone (pkpass file). The barcode needs to be scanned by smartphone at venue gates.</p>\n" +
                "<p>Please contact our Team if you need more information regarding the ticket type or method of delivery.</p>";
    }


    private DefaultRecord.Match factoryMatch(DefaultRecord.ProductResponseOneClicket productResponseOneClicket) {
        return new DefaultRecord.Match(factoryStart(productResponseOneClicket), null, factoryTeamHome(productResponseOneClicket), factoryTeamAway(productResponseOneClicket), 0, "");
    }

    private int getVenueIdFromOneClicket(DefaultRecord.ProductResponseOneClicket productResponseOneClicket) {
        if (productResponseOneClicket.location_id() != null) {
            return Integer.parseInt(productResponseOneClicket.location_id());
        } else if (productResponseOneClicket.stadium_id() != null) {
            return Integer.parseInt(productResponseOneClicket.stadium_id());
        }
        return 0;
    }

    private List<DefaultRecord.IdAndName> factoryCategory(List<DefaultRecord.TicketCategory> categories) {

        List<DefaultRecord.IdAndName> idAndNames = new ArrayList<>();

        String category = null;
        String productType = null;
        String competitionName = null;

        if (categories != null && !categories.isEmpty()) {
            productType = categories.get(0).product_type();
            competitionName = categories.get(0).name();
        }

        if (productType != null) {
            if (productType.equals("794")) {
                category = Constants.SportCategory.SOCCER.name();
            } else if (productType.equals("852")) {
                category = Constants.SportCategory.OPERA.name();
            } else if (productType.equals("802")) {
                category = Constants.SportCategory.RUGBY.name();
            } else if (productType.equals("801")) {
                category = Constants.SportCategory.TENNIS.name();
            } else if (productType.equals("851")) {
                category = Constants.SportCategory.THEATRE.name();
            } else if (productType.equals("944")) {
                category = Constants.SportCategory.MUSEUMS.name();
            } else if (productType.equals("946")) {
                category = Constants.SportCategory.MUSIC.name();
            } else if (productType.equals("863")) {
                category = Constants.SportCategory.MOTOSPORT.name();
            }

            idAndNames.add(new DefaultRecord.IdAndName(Integer.parseInt(productType), category));
            idAndNames.add(new DefaultRecord.IdAndName(1, competitionName));
        }
        return idAndNames;
    }

    private DefaultRecord.ProductImage factoryImage(String url) {
        return new DefaultRecord.ProductImage(null, url);
    }

    private DefaultRecord.Start factoryStart(DefaultRecord.ProductResponseOneClicket productResponseOneClicket) {

        return new DefaultRecord.Start(null, LocalDateTime.parse(productResponseOneClicket.date().replace(" ", "T")).atOffset(ZoneOffset.UTC), LocalDateTime.parse(productResponseOneClicket.date().replace(" ", "T")).atOffset(ZoneOffset.UTC), LocalDateTime.parse(productResponseOneClicket.date().replace(" ", "T")).atOffset(ZoneOffset.UTC).toEpochSecond());
    }

    private int factoryTeamHome(DefaultRecord.ProductResponseOneClicket productResponseOneClicket) {
        if (productResponseOneClicket != null && productResponseOneClicket.teams() != null && !productResponseOneClicket.teams().isEmpty())
            return Integer.parseInt(productResponseOneClicket.teams().getFirst().team_id());
        return 0;
    }

    private int factoryTeamAway(DefaultRecord.ProductResponseOneClicket productResponseOneClicket) {
        if (productResponseOneClicket != null && productResponseOneClicket.teams() != null && !productResponseOneClicket.teams().isEmpty() && productResponseOneClicket.teams().size() >= 2)
            return Integer.parseInt(productResponseOneClicket.teams().get(1).team_id());
        return 0;
    }

    public List<DefaultRecord.TicketCategory> categoriesById(String categortyId) throws Exception {
        HttpHeaders headers = buildHttpHeader();
        ResponseEntity<DefaultRecord.ListOneclicketCategories> responseLocation = null;
        List<DefaultRecord.OneclicketCategories> responseCategoryList = new ArrayList<>();
        List<DefaultRecord.TicketCategory> categories = new ArrayList<>();
        int actualPage = 1;

        if (mapCategories.containsKey(categortyId)) {
            log.info("Found category {}", categortyId);

            responseCategoryList.addAll(mapCategories.get(categortyId).data());
        } else {
            log.info("Search category {}", categortyId);

            do {
                String uri = String.format(super.getConnectionParameters().endPoint() + "getCategories?filters[category][id]=" + categortyId);
                try {
                    responseLocation = makeRequest(uri, headers, DefaultRecord.ListOneclicketCategories.class, HttpMethod.GET);
                    actualPage++;

                    if (responseLocation != null && responseLocation.getStatusCode().is2xxSuccessful() &&
                            responseLocation.getBody() != null && !CollectionUtils.isEmpty(responseLocation.getBody().data())) {
                        responseCategoryList.addAll(responseLocation.getBody().data());
                        mapCategories.put(categortyId, responseLocation.getBody());
                    } else {
                        break;
                    }
                } catch (Exception e) {
                    log.error("Error while fetching categories for category {}", categortyId, e);
                    actualPage++;
                }

                if (responseLocation == null) {
                    log.info("No categories found for category {}", categortyId);
                    break;
                } else if (responseLocation.getBody() == null) {
                    log.info("No categories found for category {}", categortyId);
                    break;
                } else if (responseLocation.getBody().pagination() == null) {
                    log.info("No pagination found for category {}", categortyId);
                    break;
                } else if (responseLocation.getBody().pagination().total_pages() == null) {
                    log.info("No total_page found for category {}", categortyId);
                    break;
                }
            } while (actualPage <= Objects.requireNonNull(Objects.requireNonNull(responseLocation).getBody()).pagination().total_pages());
        }

        if (responseCategoryList != null && !responseCategoryList.isEmpty())
            responseCategoryList.forEach(categorie -> categories.add(factoryCategorie(categorie)));

        return categories;
    }

    private DefaultRecord.TicketCategory factoryCategorie(DefaultRecord.OneclicketCategories oneclicketCategory) {
        return new DefaultRecord.TicketCategory(Integer.valueOf(oneclicketCategory.id()), oneclicketCategory.parent_id(), 0, oneclicketCategory.name(), null, null, null);
    }

    public DefaultRecord.Venue stadium(long stadiumId) throws Exception {
        HttpHeaders headers = buildHttpHeader();
        ResponseEntity<DefaultRecord.ListOneclicketLocations> responseLocation = null;

        String url = this.getConnectionParameters().endPoint() + "getStadiums?&filters[stadium][id]=" + stadiumId;

        try {
            responseLocation = makeRequest(url, headers, DefaultRecord.ListOneclicketLocations.class, HttpMethod.GET);
        } catch (Exception e) {
            //throw new RuntimeException("Request:" + url + "\n" + e);
            log.error("Request: {} - {}", url, e.getMessage());
        }

        if (responseLocation != null && responseLocation.getStatusCode().is2xxSuccessful()) {
            if (responseLocation.getStatusCode().is2xxSuccessful() && responseLocation.getBody() != null)
                if (responseLocation.getBody().data() != null && !responseLocation.getBody().data().isEmpty() && responseLocation.getBody().data().size() == 1)
                    return factoryVenue(responseLocation.getBody().data().getFirst());
        }

        return null;
    }

    private DefaultRecord.Venue factoryVenue(DefaultRecord.OneclicketLocation oneclicketLocation) {
        return new DefaultRecord.Venue(Integer.parseInt(oneclicketLocation.id()), oneclicketLocation.name(), null, oneclicketLocation.image_description(), null, null, null, 0, factoryImages(oneclicketLocation.versions(), (oneclicketLocation.image_src() != null ? oneclicketLocation.image_src() : null)));
    }

    private List<DefaultRecord.Image> factoryImages(List<DefaultRecord.Version> versions, String imageSrc) {
        List<DefaultRecord.Image> images = new ArrayList<>();
        if (imageSrc != null) {
            images.addFirst(new DefaultRecord.Image(Constants.MEDIA_TYPE.IMAGE.label, imageSrc));
        }
        versions.forEach(version -> images.add(factoryImage(version)));
        return images;
    }

    private DefaultRecord.Image factoryImage(DefaultRecord.Version version) {
        return new DefaultRecord.Image(Constants.MEDIA_TYPE.IMAGE.label, version.image_src());
    }

}
