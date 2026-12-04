package deniz;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Owner: Deniz (Currency Conversion Service)
 *
 * Purpose: Converts budgets and recommendation prices between USD and major world currencies.
 * Keeping exchange rates in a clean Map makes it very easy to explain and update.
 */
@Service
public class CurrencyService {

    public static class CurrencyInfo {
        private final String code;
        private final String name;
        private final String symbol;
        private final double rateFromUsd;

        public CurrencyInfo(String code, String name, String symbol, double rateFromUsd) {
            this.code = code;
            this.name = name;
            this.symbol = symbol;
            this.rateFromUsd = rateFromUsd;
        }

        public String getCode() { return code; }
        public String getName() { return name; }
        public String getSymbol() { return symbol; }
        public double getRateFromUsd() { return rateFromUsd; }
    }

    private static final Pattern USD_AMOUNT_PATTERN = Pattern.compile("\\$(\\d+(?:\\.\\d+)?)");
    private final Map<String, CurrencyInfo> currencies = new LinkedHashMap<>();

    public CurrencyService() {
        currencies.put("USD", new CurrencyInfo("USD", "US Dollar ($)", "$", 1.0));
        currencies.put("AZN", new CurrencyInfo("AZN", "Azerbaijani Manat (₼)", "₼", 1.70));
        currencies.put("EUR", new CurrencyInfo("EUR", "Euro (€)", "€", 0.92));
        currencies.put("TRY", new CurrencyInfo("TRY", "Turkish Lira (₺)", "₺", 34.50));
        currencies.put("GBP", new CurrencyInfo("GBP", "British Pound (£)", "£", 0.79));
        currencies.put("GEL", new CurrencyInfo("GEL", "Georgian Lari (₾)", "₾", 2.75));
        currencies.put("AED", new CurrencyInfo("AED", "UAE Dirham (AED)", "AED ", 3.67));
        currencies.put("JPY", new CurrencyInfo("JPY", "Japanese Yen (¥)", "¥", 152.0));
        currencies.put("CHF", new CurrencyInfo("CHF", "Swiss Franc (CHF)", "CHF ", 0.88));
        currencies.put("CAD", new CurrencyInfo("CAD", "Canadian Dollar (C$)", "C$", 1.39));
        currencies.put("AUD", new CurrencyInfo("AUD", "Australian Dollar (A$)", "A$", 1.53));
        currencies.put("RUB", new CurrencyInfo("RUB", "Russian Ruble (₽)", "₽", 98.0));
        currencies.put("SAR", new CurrencyInfo("SAR", "Saudi Riyal (SAR)", "SAR ", 3.75));
        currencies.put("KRW", new CurrencyInfo("KRW", "South Korean Won (₩)", "₩", 1390.0));
        currencies.put("INR", new CurrencyInfo("INR", "Indian Rupee (₹)", "₹", 84.5));
    }

    public List<CurrencyInfo> getSupportedCurrencies() {
        return new ArrayList<>(currencies.values());
    }

    public CurrencyInfo getCurrencyInfo(String code) {
        if (code == null || !currencies.containsKey(code)) {
            return currencies.get("USD");
        }
        return currencies.get(code);
    }

    /**
     * Converts a user's budget from their selected currency into USD for tier classification.
     */
    public double toUsd(double amount, String currencyCode) {
        CurrencyInfo info = getCurrencyInfo(currencyCode);
        return amount / info.getRateFromUsd();
    }

    /**
     * Converts a USD price string (e.g., "$120/night" or "$18-$30/meal") into the selected currency.
     */
    public String convertUsdPriceText(String priceText, String currencyCode) {
        if (priceText == null || "USD".equals(currencyCode)) {
            return priceText;
        }
        CurrencyInfo info = getCurrencyInfo(currencyCode);
        Matcher matcher = USD_AMOUNT_PATTERN.matcher(priceText);
        StringBuffer result = new StringBuffer();

        while (matcher.find()) {
            double usdValue = Double.parseDouble(matcher.group(1));
            long converted = Math.round(usdValue * info.getRateFromUsd());
            matcher.appendReplacement(result, Matcher.quoteReplacement(info.getSymbol() + converted));
        }
        matcher.appendTail(result);
        return result.toString();
    }
}
