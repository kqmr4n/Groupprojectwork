package deniz;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Owner: Deniz (Data Handling)
 *
 * Purpose: In-memory database of all 16 destinations supported by Costway.
 * Users can travel from any city to any city in this list.
 */
@Component
public class DestinationDataRepository {

    public static class DestinationProfile {
        private final String city;
        private final String country;
        private final String tagline;
        private final List<String> bestForHobbies;
        private final List<String> supportedTiers;
        private final List<RecommendationItem> hotels;
        private final List<RecommendationItem> restaurants;
        private final List<RecommendationItem> places;

        public DestinationProfile(String city, String country, String tagline,
                                  List<String> bestForHobbies, List<String> supportedTiers,
                                  List<RecommendationItem> hotels,
                                  List<RecommendationItem> restaurants,
                                  List<RecommendationItem> places) {
            this.city = city;
            this.country = country;
            this.tagline = tagline;
            this.bestForHobbies = bestForHobbies;
            this.supportedTiers = supportedTiers;
            this.hotels = hotels;
            this.restaurants = restaurants;
            this.places = places;
        }

        public String getCity() { return city; }
        public String getCountry() { return country; }
        public String getTagline() { return tagline; }
        public List<String> getBestForHobbies() { return bestForHobbies; }
        public List<String> getSupportedTiers() { return supportedTiers; }
        public List<RecommendationItem> getHotels() { return hotels; }
        public List<RecommendationItem> getRestaurants() { return restaurants; }
        public List<RecommendationItem> getPlaces() { return places; }
    }

    private final List<DestinationProfile> destinations = new ArrayList<>();

    public DestinationDataRepository() {
        loadSampleDestinations();
    }

    public List<DestinationProfile> getAllDestinations() {
        return destinations;
    }

    private void addCity(String city, String country, String tagline,
                         List<String> hobbies, List<String> tiers,
                         List<RecommendationItem> hotels,
                         List<RecommendationItem> restaurants,
                         List<RecommendationItem> places) {
        destinations.add(new DestinationProfile(city, country, tagline, hobbies, tiers, hotels, restaurants, places));
    }

    private void loadSampleDestinations() {
        // 1. Baku, Azerbaijan
        addCity("Baku", "Azerbaijan",
                "The Land of Fire—futuristic Flame Towers, UNESCO Old City (Icherisheher), Caspian Sea boulevard, and rich cuisine.",
                Arrays.asList("History & Culture", "Food & Gastronomy", "Shopping & Nightlife", "Beach & Relaxation"),
                Arrays.asList("Budget-Friendly", "Mid-Range", "Luxury"),
                Arrays.asList(
                        new RecommendationItem("Sahil Hostel & Hotel", "Central Stay", "$32/night",
                                "Clean, lively stay steps from Baku Boulevard and Fountain Square.", "Budget-Friendly", "Shopping & Nightlife"),
                        new RecommendationItem("Merchant Baku Hotel", "Boutique Hotel", "$115/night",
                                "Historic building in the city center with stylish rooms and courtyard.", "Mid-Range", "History & Culture"),
                        new RecommendationItem("Four Seasons Hotel Baku", "5-Star Luxury", "$340/night",
                                "Palatial waterfront hotel overlooking the Caspian Sea and Old City.", "Luxury", "Beach & Relaxation")
                ),
                Arrays.asList(
                        new RecommendationItem("Qutab & Dovga Street Spots", "Traditional Fast Food", "$6-$12/meal",
                                "Freshly made herb and meat qutab, tea, and local pastries near Nizami Street.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Firuze Restaurant", "Authentic Azerbaijani", "$18-$30/meal",
                                "Beloved Fountain Square restaurant serving plov, piti, and kebabs.", "Mid-Range", "Food & Gastronomy"),
                        new RecommendationItem("Shirvanshah Museum Restaurant", "Fine Cultural Dining", "$40-$65/meal",
                                "Dine inside a historic 19th-century bathhouse with live mugham music.", "Luxury", "History & Culture")
                ),
                Arrays.asList(
                        new RecommendationItem("Icherisheher & Maiden Tower", "UNESCO Old City", "Free - $10",
                                "Ancient walled city with Shirvanshahs' Palace, carpet shops, and narrow alleys.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("Heydar Aliyev Center", "Modern Architecture & Art", "$10",
                                "Zaha Hadid's iconic flowing cultural center with exhibitions and green park.", "Mid-Range", "Art & Museums"),
                        new RecommendationItem("Baku Boulevard & Highland Park", "Caspian Sea Promenade", "Free Entry",
                                "Scenic seaside walk, Little Venice, and panoramic Flame Towers night views.", "Budget-Friendly", "Beach & Relaxation")
                ));

        // 2. Istanbul, Turkey
        addCity("Istanbul", "Turkey",
                "Where East meets West—imperial palaces, bustling bazaars, Bosphorus views, and street food.",
                Arrays.asList("History & Culture", "Food & Gastronomy", "Shopping & Nightlife"),
                Arrays.asList("Budget-Friendly", "Mid-Range", "Luxury"),
                Arrays.asList(
                        new RecommendationItem("Cheers Hostel Sultanahmet", "Boutique Hostel", "$40/night",
                                "Cozy stay steps from Hagia Sophia with a rooftop terrace.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("Bankerhan Hotel Galata", "Boutique Hotel", "$130/night",
                                "Modern rooms in lively Karakoy/Galata, ideal for walking to cafes.", "Mid-Range", "Shopping & Nightlife"),
                        new RecommendationItem("Four Seasons Bosphorus", "Luxury Palace Hotel", "$420/night",
                                "19th-century Ottoman palace directly on the Bosphorus waterfront.", "Luxury", "Beach & Relaxation")
                ),
                Arrays.asList(
                        new RecommendationItem("Karakoy Gulluoglu & Street Simit", "Street Food & Cafe", "$8-$15/meal",
                                "World-famous baklava, Turkish tea, and Bosphorus-side street snacks.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Ciya Sofrasi", "Anatolian Kitchen", "$18-$30/meal",
                                "Beloved Kadikoy restaurant showcasing regional Anatolian home cooking.", "Mid-Range", "Food & Gastronomy"),
                        new RecommendationItem("Mikla", "Fine Dining Rooftop", "$75-$120/meal",
                                "Contemporary Turkish tasting menu with sweeping skyline views.", "Luxury", "Food & Gastronomy")
                ),
                Arrays.asList(
                        new RecommendationItem("Hagia Sophia & Blue Mosque", "Historic Architecture", "Free - $25",
                                "Iconic Byzantine and Ottoman masterpieces in the heart of Sultanahmet.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("Grand Bazaar & Spice Market", "Historic Markets", "Free Entry",
                                "Centuries-old covered markets for spices, ceramics, and textiles.", "Budget-Friendly", "Shopping & Nightlife"),
                        new RecommendationItem("Bosphorus Sunset Cruise", "Sightseeing", "$20-$50",
                                "Boat tour between Europe and Asia past waterfront mansions and fortresses.", "Mid-Range", "Beach & Relaxation")
                ));

        // 3. Tbilisi, Georgia
        addCity("Tbilisi", "Georgia",
                "A charming crossroads of ancient history, mountain nature, and world-famous hospitality.",
                Arrays.asList("History & Culture", "Food & Gastronomy", "Nature & Hiking"),
                Arrays.asList("Budget-Friendly", "Mid-Range"),
                Arrays.asList(
                        new RecommendationItem("Fabrika Hostel & Suites", "Trendy Hostel / Hotel", "$35/night",
                                "Vibrant converted sewing factory with courtyard cafes and social atmosphere.", "Budget-Friendly", "Shopping & Nightlife"),
                        new RecommendationItem("Rooms Hotel Tbilisi", "Boutique Design Hotel", "$140/night",
                                "Stylish boutique stay in Vera neighborhood with library lounge and garden.", "Mid-Range", "Art & Museums"),
                        new RecommendationItem("Biltmore Hotel Tbilisi", "Luxury Hotel", "$240/night",
                                "Historic landmark luxury hotel with panoramic city views and spa.", "Luxury", "Beach & Relaxation")
                ),
                Arrays.asList(
                        new RecommendationItem("Pasanauri", "Traditional Georgian", "$10-$18/meal",
                                "Famous for authentic khinkali dumplings and freshly baked khachapuri.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Shavi Lomi", "Modern Georgian Bistro", "$20-$35/meal",
                                "Hidden courtyard restaurant serving creative twists on classic Georgian dishes.", "Mid-Range", "Food & Gastronomy"),
                        new RecommendationItem("Barbarestan", "Fine Dining", "$45-$70/meal",
                                "19th-century cookbook-inspired tasting menu with Georgian wines.", "Luxury", "Food & Gastronomy")
                ),
                Arrays.asList(
                        new RecommendationItem("Narikala Fortress", "Historic Landmark", "Free Entry",
                                "4th-century hilltop fortress overlooking Old Tbilisi and the Mtkvari River.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("Abanotubani Sulfur Baths", "Cultural Experience", "$15-$40",
                                "Iconic brick-domed thermal bathhouses in the historic old town.", "Mid-Range", "Beach & Relaxation"),
                        new RecommendationItem("Kazbegi Day Trip", "Mountain Adventure", "$30-$60",
                                "Scenic drive through the Caucasus Mountains to Gergeti Trinity Church.", "Budget-Friendly", "Nature & Hiking")
                ));

        // 4. Moscow, Russia
        addCity("Moscow", "Russia",
                "Grand imperial architecture, world-class metro stations, vibrant parks, and rich cultural heritage.",
                Arrays.asList("History & Culture", "Art & Museums", "Shopping & Nightlife"),
                Arrays.asList("Budget-Friendly", "Mid-Range", "Luxury"),
                Arrays.asList(
                        new RecommendationItem("Netizen Moscow Rimskaya", "Modern Hostel", "$30/night",
                                "Stylish, budget-friendly stay with easy metro access to Red Square.", "Budget-Friendly", "Shopping & Nightlife"),
                        new RecommendationItem("Mercure Arbat Moscow", "Boutique City Hotel", "$120/night",
                                "Located on historic Arbat Street surrounded by cafes and theaters.", "Mid-Range", "History & Culture"),
                        new RecommendationItem("Four Seasons Hotel Moscow", "5-Star Luxury", "$380/night",
                                "Iconic luxury hotel directly overlooking the Kremlin and Manezhnaya Square.", "Luxury", "Art & Museums")
                ),
                Arrays.asList(
                        new RecommendationItem("Teremok & Stolovaya 57", "Local Classics", "$8-$14/meal",
                                "Traditional blini, borscht, and Russian comfort food right inside GUM.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Dr. Zhivago", "Modern Russian", "$25-$45/meal",
                                "Stylish Kremlin-view restaurant serving contemporary Russian dishes.", "Mid-Range", "Food & Gastronomy"),
                        new RecommendationItem("Cafe Pushkin", "Historic Fine Dining", "$60-$100/meal",
                                "19th-century noble mansion interior with classic Russian haute cuisine.", "Luxury", "History & Culture")
                ),
                Arrays.asList(
                        new RecommendationItem("Red Square & St. Basil's Cathedral", "Historic Center", "Free - $15",
                                "Iconic colorful domes, Kremlin walls, and historic GUM arcade.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("Tretyakov Gallery", "Art & Museums", "$10",
                                "Premier collection of Russian fine art from icons to avant-garde.", "Budget-Friendly", "Art & Museums"),
                        new RecommendationItem("Gorky Park & Moskva River Cruise", "Parks & Views", "Free - $20",
                                "Lively riverside park with bike paths, cafes, and evening boat tours.", "Budget-Friendly", "Nature & Hiking")
                ));

        // 5. London, United Kingdom
        addCity("London", "United Kingdom",
                "Royal palaces, world-famous free museums, West End shows, and diverse global food markets.",
                Arrays.asList("History & Culture", "Art & Museums", "Shopping & Nightlife", "Food & Gastronomy"),
                Arrays.asList("Mid-Range", "Luxury"),
                Arrays.asList(
                        new RecommendationItem("Wombat's City Hostel London", "Design Hostel", "$55/night",
                                "Social, clean stay near Tower Bridge and the Thames.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("CitizenM Tower of London", "Modern Boutique", "$175/night",
                                "Smart rooms with floor-to-ceiling views of Tower Bridge.", "Mid-Range", "Shopping & Nightlife"),
                        new RecommendationItem("The Savoy", "5-Star Iconic Luxury", "$580/night",
                                "Legendary Thames-side luxury hotel near Covent Garden.", "Luxury", "Art & Museums")
                ),
                Arrays.asList(
                        new RecommendationItem("Borough Market Stalls", "Street Food Market", "$10-$18/meal",
                                "Artisan pies, fresh seafood, and global street food under Victorian arches.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Dishoom Covent Garden", "Bombay Cafe", "$22-$38/meal",
                                "Wildly popular spot for black daal, ruby chicken, and spiced chai.", "Mid-Range", "Food & Gastronomy"),
                        new RecommendationItem("Sketch London", "Fine Dining & Art", "$95-$150/meal",
                                "Surrealist art-filled dining rooms with Michelin-starred cuisine.", "Luxury", "Art & Museums")
                ),
                Arrays.asList(
                        new RecommendationItem("British Museum & National Gallery", "World-Class Museums", "Free Entry",
                                "Millions of years of human history and Van Gogh masterpieces for free.", "Budget-Friendly", "Art & Museums"),
                        new RecommendationItem("Buckingham Palace & Hyde Park", "Royal Landmarks", "Free Entry",
                                "Changing of the Guard followed by a peaceful walk through Hyde Park.", "Budget-Friendly", "Nature & Hiking"),
                        new RecommendationItem("Tower of London & Camden Market", "History & Shopping", "Free - $38",
                                "Crown Jewels fortress by morning, eclectic canal-side market by afternoon.", "Mid-Range", "Shopping & Nightlife")
                ));

        // 6. Berlin, Germany
        addCity("Berlin", "Germany",
                "A vibrant creative capital of modern history, street art, green parks, and eclectic nightlife.",
                Arrays.asList("History & Culture", "Art & Museums", "Shopping & Nightlife", "Nature & Hiking"),
                Arrays.asList("Budget-Friendly", "Mid-Range"),
                Arrays.asList(
                        new RecommendationItem("Circus Hostel Berlin", "Boutique Hostel", "$38/night",
                                "Award-winning hostel in Rosenthaler Platz with its own microbrewery.", "Budget-Friendly", "Shopping & Nightlife"),
                        new RecommendationItem("25hours Hotel Bikini Berlin", "Design Hotel", "$155/night",
                                "Playful jungle-themed hotel overlooking Berlin Zoo and Tiergarten.", "Mid-Range", "Nature & Hiking"),
                        new RecommendationItem("Hotel Adlon Kempinski", "5-Star Luxury", "$390/night",
                                "Historic luxury hotel directly facing the Brandenburg Gate.", "Luxury", "History & Culture")
                ),
                Arrays.asList(
                        new RecommendationItem("Mustafa's Gemuse Kebap & Curry 36", "Iconic Street Food", "$6-$12/meal",
                                "Berlin's most famous doner kebab and currywurst spots.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Markthalle Neun", "Indoor Food Hall", "$15-$28/meal",
                                "Historic market hall in Kreuzberg with craft food stalls.", "Mid-Range", "Food & Gastronomy"),
                        new RecommendationItem("Tim Raue", "2-Michelin-Star Dining", "$140+/meal",
                                "Asian-inspired fine dining ranked among the world's best.", "Luxury", "Food & Gastronomy")
                ),
                Arrays.asList(
                        new RecommendationItem("Brandenburg Gate & Berlin Wall Memorial", "Modern History", "Free Entry",
                                "Walk along the East Side Gallery murals and iconic 18th-century gate.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("Museum Island (Museumsinsel)", "UNESCO Museums", "$15-$24",
                                "Five world-renowned art and archaeology museums on the Spree River.", "Mid-Range", "Art & Museums"),
                        new RecommendationItem("Tiergarten & Tempelhofer Feld", "Urban Parks", "Free Entry",
                                "Cycle or picnic on a former airport runway turned massive city park.", "Budget-Friendly", "Nature & Hiking")
                ));

        // 7. Paris, France
        addCity("Paris", "France",
                "Timeless boulevards, the Eiffel Tower, Louvre art treasures, and artisan patisseries.",
                Arrays.asList("Art & Museums", "History & Culture", "Food & Gastronomy", "Shopping & Nightlife"),
                Arrays.asList("Mid-Range", "Luxury"),
                Arrays.asList(
                        new RecommendationItem("The People Paris Marais", "Modern Hostel", "$55/night",
                                "Clean, stylish hostel in the charming Marais district.", "Budget-Friendly", "Shopping & Nightlife"),
                        new RecommendationItem("Hotel Le Walt", "Boutique Hotel", "$195/night",
                                "Art-inspired boutique hotel a short walk from the Eiffel Tower.", "Mid-Range", "Art & Museums"),
                        new RecommendationItem("Le Meurice", "Palace Luxury", "$750/night",
                                "Opulent 5-star palace overlooking the Tuileries Garden.", "Luxury", "History & Culture")
                ),
                Arrays.asList(
                        new RecommendationItem("L'As du Fallafel & Local Boulangeries", "Street Food & Pastries", "$9-$16/meal",
                                "Fresh croissants, baguettes, and the Marais's best falafel.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Bouillon Chartier", "Historic French Bistro", "$20-$35/meal",
                                "Belle Epoque dining hall serving classic French dishes at fair prices.", "Mid-Range", "Food & Gastronomy"),
                        new RecommendationItem("Le Jules Verne", "Eiffel Tower Fine Dining", "$160+/meal",
                                "Gourmet French cuisine inside the Eiffel Tower with panoramic views.", "Luxury", "Food & Gastronomy")
                ),
                Arrays.asList(
                        new RecommendationItem("Louvre & Musee d'Orsay", "Art & Museums", "$20-$24",
                                "Home to the Mona Lisa, Venus de Milo, and Impressionist masterpieces.", "Mid-Range", "Art & Museums"),
                        new RecommendationItem("Eiffel Tower & Seine River Walk", "Iconic Sights", "Free - $30",
                                "Stroll along the UNESCO-listed Seine banks to Trocadero.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("Montmartre & Champs-Elysees", "Culture & Shopping", "Free Entry",
                                "Bohemian hilltop village around Sacre-Coeur and famous shopping avenue.", "Budget-Friendly", "Shopping & Nightlife")
                ));

        // 8. Rome, Italy
        addCity("Rome", "Italy",
                "An open-air museum of ancient ruins, Renaissance art, and unforgettable pasta.",
                Arrays.asList("History & Culture", "Art & Museums", "Food & Gastronomy"),
                Arrays.asList("Mid-Range", "Luxury"),
                Arrays.asList(
                        new RecommendationItem("The RomeHello", "Boutique Hostel", "$65/night",
                                "Clean, social, and centrally located near Termini and major sights.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("Hotel Artemide", "4-Star Classic Hotel", "$180/night",
                                "Elegant hotel on Via Nazionale within walking distance of the Trevi Fountain.", "Mid-Range", "Art & Museums"),
                        new RecommendationItem("Hotel de Russie", "5-Star Luxury", "$550/night",
                                "Iconic luxury retreat near Piazza del Popolo with terraced gardens.", "Luxury", "Beach & Relaxation")
                ),
                Arrays.asList(
                        new RecommendationItem("Supplizio", "Roman Street Food", "$10-$16/meal",
                                "Crispy golden suppli rice balls and quick Roman classics.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Trattoria Da Enzo al 29", "Authentic Trattoria", "$25-$40/meal",
                                "Cozy Trastevere spot famous for cacio e pepe and carbonara.", "Mid-Range", "Food & Gastronomy"),
                        new RecommendationItem("La Pergola", "Michelin Fine Dining", "$150+/meal",
                                "Three-Michelin-star panoramic dining overlooking Rome.", "Luxury", "Food & Gastronomy")
                ),
                Arrays.asList(
                        new RecommendationItem("Colosseum & Roman Forum", "Ancient History", "$20-$35",
                                "Walk through the heart of the Roman Empire's most famous arena.", "Mid-Range", "History & Culture"),
                        new RecommendationItem("Vatican Museums & Sistine Chapel", "Art & Museums", "$25-$40",
                                "Masterpieces by Michelangelo and Raphael in one of the world's top museums.", "Mid-Range", "Art & Museums"),
                        new RecommendationItem("Trevi Fountain & Piazza Navona", "City Walk", "Free Entry",
                                "Baroque fountains, lively piazzas, and evening gelato strolls.", "Budget-Friendly", "Shopping & Nightlife")
                ));

        // 9. Barcelona, Spain
        addCity("Barcelona", "Spain",
                "Mediterranean beaches meet Gaudi's surreal architecture and vibrant tapas culture.",
                Arrays.asList("Art & Museums", "Beach & Relaxation", "Shopping & Nightlife", "Food & Gastronomy"),
                Arrays.asList("Mid-Range", "Luxury"),
                Arrays.asList(
                        new RecommendationItem("Generator Barcelona", "Design Hostel", "$55/night",
                                "Colorful, modern stay in the trendy Gracia district.", "Budget-Friendly", "Shopping & Nightlife"),
                        new RecommendationItem("Hotel Jazz", "Modern City Hotel", "$165/night",
                                "Central hotel with a rooftop pool near Las Ramblas.", "Mid-Range", "Beach & Relaxation"),
                        new RecommendationItem("W Barcelona", "Luxury Beachfront", "$390/night",
                                "Iconic sail-shaped hotel directly on Barceloneta Beach.", "Luxury", "Beach & Relaxation")
                ),
                Arrays.asList(
                        new RecommendationItem("La Boqueria Market Stalls", "Food Market", "$10-$18/meal",
                                "Fresh tapas, seafood cones, and fruit smoothies in a historic market.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("El Nacional", "Tapas & Wine Hall", "$25-$45/meal",
                                "Beautifully restored modernist hall with multiple Spanish dining concepts.", "Mid-Range", "Food & Gastronomy"),
                        new RecommendationItem("Disfrutar", "Avant-Garde Dining", "$180+/meal",
                                "World-renowned creative Catalan tasting menu.", "Luxury", "Food & Gastronomy")
                ),
                Arrays.asList(
                        new RecommendationItem("Sagrada Familia", "Architectural Marvel", "$30-$40",
                                "Antoni Gaudi's awe-inspiring basilica with rainbow stained glass.", "Mid-Range", "Art & Museums"),
                        new RecommendationItem("Barceloneta Beach", "Beach & Boardwalk", "Free Entry",
                                "Golden Mediterranean coastline perfect for relaxing and sunset walks.", "Budget-Friendly", "Beach & Relaxation"),
                        new RecommendationItem("Gothic Quarter & Park Guell", "Culture & Views", "Free - $12",
                                "Medieval alleys and mosaic-covered hilltop park overlooking the city.", "Budget-Friendly", "History & Culture")
                ));

        // 10. Dubai, UAE
        addCity("Dubai", "UAE",
                "Record-breaking skyscrapers, golden desert safaris, luxury malls, and sunny Arabian beaches.",
                Arrays.asList("Shopping & Nightlife", "Beach & Relaxation", "Food & Gastronomy", "Nature & Hiking"),
                Arrays.asList("Mid-Range", "Luxury"),
                Arrays.asList(
                        new RecommendationItem("Rove Downtown", "Modern Urban Hotel", "$85/night",
                                "Stylish, great-value hotel right next to Burj Khalifa and Dubai Mall.", "Budget-Friendly", "Shopping & Nightlife"),
                        new RecommendationItem("Address Dubai Marina", "Waterfront 5-Star", "$210/night",
                                "Infinity pool views over Dubai Marina yachts and beach access.", "Mid-Range", "Beach & Relaxation"),
                        new RecommendationItem("Atlantis The Royal", "Ultra-Luxury Resort", "$650/night",
                                "Iconic Palm Jumeirah resort with sky pools and celebrity restaurants.", "Luxury", "Beach & Relaxation")
                ),
                Arrays.asList(
                        new RecommendationItem("Al Ustad Special Kabab & Ravi", "Local Heritage Eats", "$10-$18/meal",
                                "Beloved Old Dubai eateries famous for grilled kebabs and curries.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Arabian Tea House", "Emirati Cuisine", "$20-$35/meal",
                                "Peaceful courtyard in Al Fahidi serving traditional Emirati breakfast and tea.", "Mid-Range", "History & Culture"),
                        new RecommendationItem("Ossiano", "Underwater Fine Dining", "$180+/meal",
                                "Michelin-starred seafood tasting menu beside a giant aquarium.", "Luxury", "Food & Gastronomy")
                ),
                Arrays.asList(
                        new RecommendationItem("Burj Khalifa & Dubai Mall", "Skyline & Shopping", "Free - $45",
                                "World's tallest tower, dancing fountains, and massive shopping complex.", "Mid-Range", "Shopping & Nightlife"),
                        new RecommendationItem("Desert Safari & Dune Bashing", "Desert Adventure", "$45-$75",
                                "Sunset 4x4 dune ride, camel trek, and Bedouin-style BBQ dinner.", "Mid-Range", "Nature & Hiking"),
                        new RecommendationItem("JBR Beach & Al Fahidi Old Town", "Beach & Heritage", "Free Entry",
                                "Relax on golden sands or explore wind-tower heritage alleys.", "Budget-Friendly", "Beach & Relaxation")
                ));

        // 11. New York, USA
        addCity("New York", "USA",
                "The city that never sleeps—skyscrapers, Central Park, Broadway, and food from every culture.",
                Arrays.asList("Art & Museums", "Shopping & Nightlife", "Food & Gastronomy", "History & Culture"),
                Arrays.asList("Mid-Range", "Luxury"),
                Arrays.asList(
                        new RecommendationItem("HI New York City Hostel", "Historic Hostel", "$65/night",
                                "Castle-like hostel on the Upper West Side near Central Park.", "Budget-Friendly", "Nature & Hiking"),
                        new RecommendationItem("Arlo Midtown", "Modern Boutique Hotel", "$210/night",
                                "Sleek rooms steps from Times Square, Broadway, and Hudson Yards.", "Mid-Range", "Shopping & Nightlife"),
                        new RecommendationItem("The Plaza Hotel", "5-Star Iconic Luxury", "$720/night",
                                "Landmark luxury hotel at the corner of Central Park and Fifth Avenue.", "Luxury", "Art & Museums")
                ),
                Arrays.asList(
                        new RecommendationItem("Joe's Pizza & Chinatown Dumplings", "NYC Street Food", "$6-$14/meal",
                                "Classic New York slices, bagels, and $5 dumpling plates.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Katz's Delicatessen", "Historic Deli", "$25-$35/meal",
                                "World-famous Lower East Side deli serving towering pastrami sandwiches.", "Mid-Range", "History & Culture"),
                        new RecommendationItem("Le Bernardin", "3-Michelin-Star Seafood", "$190+/meal",
                                "Refined French seafood dining in Midtown Manhattan.", "Luxury", "Food & Gastronomy")
                ),
                Arrays.asList(
                        new RecommendationItem("Central Park & High Line", "Urban Nature", "Free Entry",
                                "Iconic green oasis in Manhattan and elevated park above Chelsea.", "Budget-Friendly", "Nature & Hiking"),
                        new RecommendationItem("Metropolitan Museum of Art (The Met)", "Art & Museums", "$30",
                                "5,000 years of art from Egyptian temples to modern masterpieces.", "Mid-Range", "Art & Museums"),
                        new RecommendationItem("Times Square, Brooklyn Bridge & DUMBO", "City Icons", "Free Entry",
                                "Walk across the historic bridge for unforgettable skyline views.", "Budget-Friendly", "Shopping & Nightlife")
                ));

        // 12. Tokyo, Japan
        addCity("Tokyo", "Japan",
                "Neon-lit Shibuya crossings, serene Meiji Shrine forests, and unmatched ramen & sushi.",
                Arrays.asList("Food & Gastronomy", "Shopping & Nightlife", "Art & Museums", "History & Culture"),
                Arrays.asList("Budget-Friendly", "Mid-Range", "Luxury"),
                Arrays.asList(
                        new RecommendationItem("Nui. Hostel & Bar Lounge", "Design Hostel", "$38/night",
                                "Stylish riverside hostel in Kuramae with craft coffee bar.", "Budget-Friendly", "Shopping & Nightlife"),
                        new RecommendationItem("Hotel Gracery Shinjuku", "Modern City Hotel", "$155/night",
                                "Famous Godzilla-head terrace hotel in the heart of Shinjuku.", "Mid-Range", "Shopping & Nightlife"),
                        new RecommendationItem("Aman Tokyo", "5-Star Sky Sanctuary", "$680/night",
                                "Minimalist Japanese luxury high above Otemachi with Imperial Palace views.", "Luxury", "Beach & Relaxation")
                ),
                Arrays.asList(
                        new RecommendationItem("Ichiran Ramen & Tsukiji Outer Market", "Ramen & Street Food", "$10-$18/meal",
                                "Rich tonkotsu ramen and fresh seafood skewers at Tsukiji.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Gyukatsu Motomura", "Japanese Cutlet", "$18-$28/meal",
                                "Crispy beef cutlet seared to perfection on your own mini stone grill.", "Mid-Range", "Food & Gastronomy"),
                        new RecommendationItem("Sukiyabashi Jiro / Ginza Omakase", "Fine Sushi Dining", "$160+/meal",
                                "World-class seasonal omakase sushi experience in Ginza.", "Luxury", "Food & Gastronomy")
                ),
                Arrays.asList(
                        new RecommendationItem("Senso-ji Temple & Meiji Jingu Shrine", "Historic Shrines", "Free Entry",
                                "Ancient Buddhist temple in Asakusa and forested Shinto shrine in Harajuku.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("teamLab Planets", "Digital Art Museum", "$28",
                                "Immersive, interactive light and water art installations.", "Mid-Range", "Art & Museums"),
                        new RecommendationItem("Shibuya Crossing & Shinjuku Night Walk", "City & Shopping", "Free Entry",
                                "World's busiest pedestrian crossing, anime shops, and neon alleys.", "Budget-Friendly", "Shopping & Nightlife")
                ));

        // 13. Kyoto, Japan
        addCity("Kyoto", "Japan",
                "Tranquil Zen gardens, wooden temples, bamboo forests, and refined Japanese cuisine.",
                Arrays.asList("History & Culture", "Nature & Hiking", "Art & Museums", "Food & Gastronomy"),
                Arrays.asList("Mid-Range", "Luxury"),
                Arrays.asList(
                        new RecommendationItem("Piece Hostel Sanjo", "Modern Japanese Hostel", "$45/night",
                                "Minimalist, spotless design hostel close to Nishiki Market.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("Hotel Kanra Kyoto", "Machiya-Style Hotel", "$175/night",
                                "Blends modern comfort with traditional tatami mats and cedar tubs.", "Mid-Range", "Art & Museums"),
                        new RecommendationItem("Aman Kyoto", "Luxury Forest Ryokan", "$600/night",
                                "Secluded forest sanctuary with private hot spring onsen baths.", "Luxury", "Beach & Relaxation")
                ),
                Arrays.asList(
                        new RecommendationItem("Nishiki Market & Ramen", "Street Food & Ramen", "$10-$16/meal",
                                "Sample matcha sweets, takoyaki, and rich Kyoto-style ramen.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Omen Gion", "Traditional Udon", "$18-$28/meal",
                                "Warm handmade udon noodles with seasonal Kyoto vegetables.", "Mid-Range", "Food & Gastronomy"),
                        new RecommendationItem("Kikunoi Honten", "Kaiseki Fine Dining", "$140+/meal",
                                "Multi-course seasonal Japanese haute cuisine in a serene garden setting.", "Luxury", "Food & Gastronomy")
                ),
                Arrays.asList(
                        new RecommendationItem("Fushimi Inari Shrine", "Historic Shrine", "Free Entry",
                                "Thousands of vermilion torii gates winding up a forested mountain trail.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("Arashiyama Bamboo Grove", "Nature Walk", "Free Entry",
                                "Towering green bamboo stalks and scenic riverside mountain views.", "Budget-Friendly", "Nature & Hiking"),
                        new RecommendationItem("Kinkaku-ji (Golden Pavilion)", "Zen Temple & Art", "$4",
                                "Shimmering gold-leaf temple reflected in a tranquil mirror pond.", "Budget-Friendly", "Art & Museums")
                ));

        // 14. Bali, Indonesia
        addCity("Bali", "Indonesia",
                "Lush tropical rice terraces, serene beaches, ancient temples, and wellness retreats.",
                Arrays.asList("Nature & Hiking", "Beach & Relaxation", "History & Culture"),
                Arrays.asList("Budget-Friendly", "Mid-Range", "Luxury"),
                Arrays.asList(
                        new RecommendationItem("Puri Garden Hotel & Hostel", "Boutique Stay", "$30/night",
                                "Relaxing Ubud stay with pool, yoga sessions, and friendly travelers.", "Budget-Friendly", "Beach & Relaxation"),
                        new RecommendationItem("Alaya Resort Ubud", "Nature Resort", "$120/night",
                                "Balinese-style resort surrounded by lush gardens and rice paddies.", "Mid-Range", "Nature & Hiking"),
                        new RecommendationItem("Four Seasons Resort Sayan", "Luxury Jungle Villa", "$450/night",
                                "Award-winning river valley villas nestled in tropical rainforest.", "Luxury", "Beach & Relaxation")
                ),
                Arrays.asList(
                        new RecommendationItem("Warung Biah Biah", "Local Balinese Warung", "$6-$12/meal",
                                "Authentic nasi campur, satay, and fresh tropical juices.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Clear Cafe Ubud", "Healthy & Fusion", "$15-$25/meal",
                                "Bamboo interior cafe known for smoothie bowls and Indonesian dishes.", "Mid-Range", "Food & Gastronomy"),
                        new RecommendationItem("Locavore NXT", "Fine Dining", "$80-$110/meal",
                                "Celebrated farm-to-table tasting menu using local Indonesian ingredients.", "Luxury", "Food & Gastronomy")
                ),
                Arrays.asList(
                        new RecommendationItem("Tegalalang Rice Terraces", "Nature & Photography", "$2-$5",
                                "Iconic emerald-green terraced paddies in Ubud's highlands.", "Budget-Friendly", "Nature & Hiking"),
                        new RecommendationItem("Uluwatu Cliff Temple", "Culture & Sunset", "$5",
                                "Dramatic clifftop sea temple with traditional Kecak fire dance at sunset.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("Nusa Penida Island Tour", "Beach & Snorkeling", "$35-$65",
                                "Day boat trip to crystal-clear coves and dramatic coastal cliffs.", "Mid-Range", "Beach & Relaxation")
                ));

        // 15. Riyadh, Saudi Arabia
        addCity("Riyadh", "Saudi Arabia",
                "A rising desert metropolis blending mud-brick heritage at Diriyah with futuristic skyscrapers.",
                Arrays.asList("History & Culture", "Shopping & Nightlife", "Nature & Hiking", "Food & Gastronomy"),
                Arrays.asList("Mid-Range", "Luxury"),
                Arrays.asList(
                        new RecommendationItem("Holiday Inn Riyadh Al Qasr", "Modern City Hotel", "$85/night",
                                "Comfortable central hotel close to Olaya shopping and cafes.", "Budget-Friendly", "Shopping & Nightlife"),
                        new RecommendationItem("Hyatt Regency Riyadh Olaya", "Business & Leisure", "$175/night",
                                "Sleek tower hotel near Kingdom Centre and Boulevard Riyadh City.", "Mid-Range", "Shopping & Nightlife"),
                        new RecommendationItem("The Ritz-Carlton Riyadh", "Palace Luxury", "$420/night",
                                "Grand Arabian palace hotel set amidst lush palm gardens.", "Luxury", "Beach & Relaxation")
                ),
                Arrays.asList(
                        new RecommendationItem("Mama Noura & Al Baik", "Local Favorites", "$7-$14/meal",
                                "Famous Riyadh shawarma, fresh juices, and crispy broasted chicken.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Najd Village", "Traditional Saudi", "$22-$38/meal",
                                "Authentic kabsa, jareesh, and Arabic coffee served in floor-seating rooms.", "Mid-Range", "History & Culture"),
                        new RecommendationItem("Takya", "Modern Saudi Fine Dining", "$60-$95/meal",
                                "Upscale regional Saudi dishes overlooking historic At-Turaif in Diriyah.", "Luxury", "Food & Gastronomy")
                ),
                Arrays.asList(
                        new RecommendationItem("Diriyah & At-Turaif UNESCO Site", "Historic Heritage", "Free - $15",
                                "Restored 18th-century mud-brick capital with museums and riverside cafes.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("Edge of the World (Jebel Fihrayn)", "Desert & Hiking", "$45-$80",
                                "Dramatic desert cliffs offering sweeping views over an ancient sea bed.", "Mid-Range", "Nature & Hiking"),
                        new RecommendationItem("Kingdom Centre Sky Bridge & Boulevard", "Views & Entertainment", "$18",
                                "Glass skybridge 300m above Riyadh plus lively evening dining district.", "Mid-Range", "Shopping & Nightlife")
                ));

        // 16. Seoul, South Korea
        addCity("Seoul", "South Korea",
                "Royal Joseon palaces beside K-pop culture, 24-hour street markets, and scenic mountain trails.",
                Arrays.asList("Food & Gastronomy", "Shopping & Nightlife", "History & Culture", "Nature & Hiking"),
                Arrays.asList("Budget-Friendly", "Mid-Range", "Luxury"),
                Arrays.asList(
                        new RecommendationItem("Step Inn Myeongdong", "Central Guesthouse", "$42/night",
                                "Clean, friendly stay right in Seoul's top shopping and street food hub.", "Budget-Friendly", "Shopping & Nightlife"),
                        new RecommendationItem("L7 Hongdae by LOTTE", "Trendy Design Hotel", "$140/night",
                                "Rooftop pool hotel in Hongdae surrounded by indie music and cafes.", "Mid-Range", "Shopping & Nightlife"),
                        new RecommendationItem("Signiel Seoul", "5-Star Skyscraper Luxury", "$460/night",
                                "Ultra-luxury rooms inside Lotte World Tower with breathtaking city views.", "Luxury", "Art & Museums")
                ),
                Arrays.asList(
                        new RecommendationItem("Gwangjang Market & Myeongdong Stalls", "Korean Street Food", "$8-$15/meal",
                                "Sizzling bindaetteok pancakes, tteokbokki, and knife-cut kalguksu noodles.", "Budget-Friendly", "Food & Gastronomy"),
                        new RecommendationItem("Maple Tree House", "Korean BBQ", "$25-$42/meal",
                                "Premium samgyeopsal and marinated galbi grilled at your table.", "Mid-Range", "Food & Gastronomy"),
                        new RecommendationItem("Mingles", "2-Michelin-Star Korean", "$150+/meal",
                                "Modern Korean tasting menu blending traditional fermentation with fine dining.", "Luxury", "Food & Gastronomy")
                ),
                Arrays.asList(
                        new RecommendationItem("Gyeongbokgung Palace & Bukchon Village", "Royal History", "Free - $3",
                                "Grand 14th-century palace and preserved traditional hanok neighborhood.", "Budget-Friendly", "History & Culture"),
                        new RecommendationItem("Namsan Seoul Tower & Cheonggyecheon", "Views & Urban Nature", "Free - $16",
                                "Scenic mountain cable car and illuminated stream walk through downtown.", "Budget-Friendly", "Nature & Hiking"),
                        new RecommendationItem("Hongdae & Starfield COEX Library", "Shopping & Culture", "Free Entry",
                                "Youthful arts district and iconic towering bookshelf atrium.", "Budget-Friendly", "Shopping & Nightlife")
                ));
    }
}
