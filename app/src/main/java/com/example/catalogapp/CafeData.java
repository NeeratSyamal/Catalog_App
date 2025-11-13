package com.example.catalogapp;

import java.util.ArrayList;
import java.util.List;

public class CafeData {

    // Keep a static list of all cafes
    private static List<Cafe> cafes;

    // Keep a static list of favourite cafes
    private static List<Cafe> favouriteCafes = new ArrayList<>();

    public static List<Cafe> getCafes() {
        if (cafes == null) {
            cafes = new ArrayList<>();

            cafes.add(new Cafe(
                    "Best Wishes",
                    "Coffee, bagels, pastries and good tunes. What more do you need from a local?",
                    "Fremantle",
                    "https://www.facebook.com/bestwishescoffee/",
                    R.drawable.best_wishes));


            cafes.add(new Cafe(
                    "Bib & Tucker",
                    "Modern Australian by the beach.",
                    "Leighton Beach",
                    "https://bibandtucker.net.au/",
                    R.drawable.bib_tucker));

            cafes.add(new Cafe(
                    "Bossman",
                    "Come for the good coffee, but don’t leave without a sweet galaktobureko.",
                    "Mount Lawley",
                    "https://www.bossmancoffee.com/",
                    R.drawable.bossman));

            cafes.add(new Cafe(
                    "Boucla",
                    "Greek heritage means everything at this charming cafe.",
                    "Subiaco",
                    "https://www.boucla.com.au/",
                    R.drawable.boucla));

            cafes.add(new Cafe(
                    "Cafe Pastel",
                    "There are only two things to buy at this little bakery: coffee and picture-perfect Portuguese custard tarts.",
                    "Northbridge",
                    "https://www.facebook.com/CAFEPASTELPERTH/",
                    R.drawable.cafe_pastel));

            cafes.add(new Cafe(
                    "Crooked Spire",
                    "Coffee with a side of street art and live music.",
                    "Midland",
                    "https://www.crookedspire.net/",
                    R.drawable.crooked_spire));

            cafes.add(new Cafe(
                    "Deli Continental",
                    "This former pop-up now has a permanent deli serving benchmark.",
                    "Inglewood",
                    "https://www.instagram.com/delis_continental/?hl=en",
                    R.drawable.deli_continental));

            cafes.add(new Cafe(
                    "Engine Room Expresso",
                    "Takeaway coffee with bagels, crumpets and breakfast cups.",
                    "North Perth",
                    "https://www.facebook.com/EngineRoomEspresso",
                    R.drawable.engine_room_expresso));

            cafes.add(new Cafe(
                    "Everyday Bread",
                    "A suburban bakery making fast friends with outstanding baguettes.",
                    "Willage",
                    "https://www.instagram.com/everyday__bread/",
                    R.drawable.everyday_bread));

            cafes.add(new Cafe(
                    "Gesha",
                    "An all-Italian coffee roaster named after the most venerated of beans.",
                    "Fremantle",
                    "https://www.geshacoffeeco.com/cafe/",
                    R.drawable.gesha));
        }

        return cafes;
    }

    public static void updateFavourite(Cafe cafe, boolean isFavourite) {
        cafe.setFavourite(isFavourite);
        if (isFavourite) {
            if (!favouriteCafes.contains(cafe)) favouriteCafes.add(cafe);
        } else {
            favouriteCafes.remove(cafe);
        }
    }

    public static List<Cafe> getFavouriteCafes() {
        return favouriteCafes;
    }
}
