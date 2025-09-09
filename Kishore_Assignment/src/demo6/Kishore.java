package demo6;
import java.util.*;




	// ================= Subscriber Class =================
	class Subscriber {
	    private int id;
	    private String name;
	    private String email;
	    private String status;
	    private List<String> tags;

	    public Subscriber(int id, String name, String email, String status) {
	        this.id = id;
	        this.name = name;
	        this.email = email;
	        this.status = status;
	        this.tags = new ArrayList<>();
	    }

	    public int getId() { return id; }
	    public String getName() { return name; }
	    public String getEmail() { return email; }
	    public String getStatus() { return status; }
	    public List<String> getTags() { return tags; }

	    public void setStatus(String status) { this.status = status; }
	    public void addTag(String tag) { tags.add(tag); }
	    public void removeTag(String tag) { tags.remove(tag); }

	    public void printInfo() {
	        System.out.println("Subscriber [ID=" + id + ", Name=" + name + ", Email=" + email +
	                ", Status=" + status + ", Tags=" + tags + "]");
	    }
	}

	// ================= EmailTemplate Class =================
	class EmailTemplate {
	    private int templateId;
	    private String name;
	    private String subject;
	    private String body;
	    private List<String> placeholders;

	    public EmailTemplate(int templateId, String name, String subject, String body) {
	        this.templateId = templateId;
	        this.name = name;
	        this.subject = subject;
	        this.body = body;
	        this.placeholders = new ArrayList<>();
	    }

	    public int getTemplateId() { return templateId; }
	    public String getName() { return name; }
	    public String getSubject() { return subject; }
	    public String getBody() { return body; }
	    public List<String> getPlaceholders() { return placeholders; }

	    public void addPlaceholder(String ph) { placeholders.add(ph); }
	    public void printTemplate() {
	        System.out.println("Template [ID=" + templateId + ", Name=" + name +
	                ", Subject=" + subject + ", Body=" + body + "]");
	    }
	}

	// ================= Campaign Base Class =================
	class Campaign {
	    protected int campaignId;
	    protected EmailTemplate template;
	    protected List<Subscriber> audience;
	    protected String scheduleTime;
	    protected Map<String, Integer> metrics;

	    public Campaign(int campaignId, EmailTemplate template, String scheduleTime) {
	        this.campaignId = campaignId;
	        this.template = template;
	        this.scheduleTime = scheduleTime;
	        this.audience = new ArrayList<>();
	        this.metrics = new HashMap<>();
	        metrics.put("opens", 0);
	        metrics.put("clicks", 0);
	        metrics.put("unsubscribes", 0);
	    }

	    public void addSubscriber(Subscriber s) { audience.add(s); }
	    public void schedule() {
	        System.out.println("Campaign " + campaignId + " scheduled at " + scheduleTime);
	    }

	    // Method Overloading
	    public void schedule(String newTime) {
	        this.scheduleTime = newTime;
	        System.out.println("Campaign " + campaignId + " rescheduled to " + newTime);
	    }

	    public void sendNow() {
	        System.out.println("Sending campaign " + campaignId + " to " + audience.size() + " subscribers.");
	    }

	    // Method Overriding (to be overridden by subclasses)
	    public void report() {
	        System.out.println("Campaign Report [ID=" + campaignId + "] " + metrics);
	    }

	    public void updateMetric(String key, int value) {
	        metrics.put(key, metrics.getOrDefault(key, 0) + value);
	    }
	}

	// ================= Inheritance (PromotionalCampaign, TransactionalCampaign) =================
	class PromotionalCampaign extends Campaign {
	    public PromotionalCampaign(int id, EmailTemplate template, String time) {
	        super(id, template, time);
	    }

	    @Override
	    public void report() {
	        System.out.println("Promotional Campaign Report [ID=" + campaignId + "]");
	        System.out.println("Opens: " + metrics.get("opens") + ", Clicks: " + metrics.get("clicks"));
	    }
	}

	class TransactionalCampaign extends Campaign {
	    public TransactionalCampaign(int id, EmailTemplate template, String time) {
	        super(id, template, time);
	    }

	    @Override
	    public void report() {
	        System.out.println("Transactional Campaign Report [ID=" + campaignId + "]");
	        System.out.println("Opens: " + metrics.get("opens") + ", Unsubscribes: " + metrics.get("unsubscribes"));
	    }
	}

	// ================= CampaignService Class =================
	class CampaignService {
	    private List<Campaign> campaigns;

	    public CampaignService() {
	        this.campaigns = new ArrayList<>();
	    }

	    public void createAudience(Campaign c, List<Subscriber> subs) {
	        for (Subscriber s : subs) {
	            c.addSubscriber(s);
	        }
	    }

	    public void scheduleCampaign(Campaign c) {
	        c.schedule();
	        campaigns.add(c);
	    }

	    public void sendCampaign(Campaign c) {
	        c.sendNow();
	    }

	    public void trackMetrics(Campaign c, String metric, int value) {
	        c.updateMetric(metric, value);
	    }

	    public void generateReports() {
	        for (Campaign c : campaigns) {
	            c.report(); // Polymorphism
	        }
	    }
	}

	// ================= Main Class =================
	public class Kishore {
	    public static void main(String[] args) {
	        // Create Subscribers
	        Subscriber s1 = new Subscriber(1, "Alice", "alice@email.com", "active");
	        Subscriber s2 = new Subscriber(2, "Bob", "bob@email.com", "active");
	        s1.addTag("premium");
	        s2.addTag("new");

	        // Create Template
	        EmailTemplate t1 = new EmailTemplate(101, "PromoTemplate", "Big Sale!", "Hello, check our offers!");
	        t1.addPlaceholder("{name}");

	        // Create Campaigns
	        Campaign promo = new PromotionalCampaign(201, t1, "10:00 AM");
	        Campaign trans = new TransactionalCampaign(202, t1, "12:00 PM");

	        // Campaign Service
	        CampaignService service = new CampaignService();
	        service.createAudience(promo, Arrays.asList(s1, s2));
	        service.createAudience(trans, Arrays.asList(s1));

	        service.scheduleCampaign(promo);
	        service.scheduleCampaign(trans);

	        service.sendCampaign(promo);
	        service.trackMetrics(promo, "opens", 50);
	        service.trackMetrics(promo, "clicks", 20);

	        service.sendCampaign(trans);
	        service.trackMetrics(trans, "opens", 10);
	        service.trackMetrics(trans, "unsubscribes", 1);

	        // Generate Reports (Polymorphism in action)
	        service.generateReports();
	    }
	}

