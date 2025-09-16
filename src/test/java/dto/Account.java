package dto;

public class Account {
    String name;
    String phone;
    String fax;
    String rating;
    String namber;
    String type;
    String industry;
    String ownership;
    String site;
    String Bstreet;
    String Sstreet;

    public Account(String name, String phone, String fax, String rating, String namber, String type,
                   String industry, String ownership, String site, String bstreet, String sstreet) {
        this.rating = rating;
        this.name = name;
        this.Sstreet = sstreet;
        this.Bstreet = bstreet;
        this.site = site;
        this.ownership = ownership;
        this.industry = industry;
        this.type = type;
        this.namber = namber;
        this.fax = fax;
        this.phone = phone;

    }

    public String getName() {
        return name;
    }

    public String getSstreet() {
        return Sstreet;
    }

    public String getBstreet() {
        return Bstreet;
    }

    public String getSite() {
        return site;
    }

    public String getOwnership() {
        return ownership;
    }

    public String getIndustry() {
        return industry;
    }

    public String getType() {
        return type;
    }

    public String getNamber() {
        return namber;
    }

    public String getRating() {
        return rating;
    }

    public String getFax() {
        return fax;
    }

    public String getPhone() {
        return phone;
    }
}
