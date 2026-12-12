package com.legalaid.service;

import com.legalaid.dto.ChatbotResponse;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;

/**
 * Simple rule-based information assistant for the portal's chatbot widget.
 * Matches user messages against verified awareness topics and never provides
 * personalised legal advice or automated eligibility decisions.
 */
@Service
public class ChatbotService {

    private static final String DISCLAIMER =
            "This chatbot provides general legal information only and does not provide professional legal advice.";

    private static final List<String> DEFAULT_SUGGESTIONS = List.of(
            "What is free legal aid?",
            "What are my rights if arrested by police?",
            "How does the Consumer Protection Act, 2019 protect buyers?",
            "Where can I find official legal-aid contacts?"
    );

    private static final List<ChatRule> RULES = List.of(
            new ChatRule(
                    "Boundaries & Awareness Scope",
                    List.of("advise me", "my case", "am i eligible", "check my eligibility",
                            "hire a lawyer", "connect me with a lawyer", "connect to a lawyer",
                            "represent me", "fight my case", "will i win", "can i sue",
                            "help me file a case", "personal advice", "legal advice for me"),
                    "This portal is an awareness platform and cannot give personalised legal advice, "
                            + "decide individual eligibility, or connect you directly with a lawyer. "
                            + "For official guidance on free legal services in India, please visit the "
                            + "National Legal Services Authority (NALSA) website or call the pan-India "
                            + "toll-free legal aid helpline 15100 to reach your State or District Legal Services Authority.",
                    "free-legal-aid",
                    "https://nalsa.gov.in",
                    List.of(
                            "What is free legal aid?",
                            "Who can generally receive free legal aid under Section 12?",
                            "Where can I find official legal-aid contacts?"
                    )
            ),
            new ChatRule(
                    "Free Legal Aid",
                    List.of("legal aid", "nalsa", "15100", "dlsa", "kslsa", "lok adalat",
                            "section 12", "free legal", "free lawyer", "eligibility", "eligible",
                            "apply for legal aid", "apply for free legal", "tele-law", "nyaya bandhu"),
                    "Free legal aid refers to legal assistance provided to eligible persons under the "
                            + "Legal Services Authorities Act, 1987 (guided by Article 39A of the Constitution). "
                            + "Under Section 12 of the Act, categories generally covered include women and children, "
                            + "members of Scheduled Castes or Scheduled Tribes, persons with disabilities, industrial workmen, "
                            + "persons in custody, victims of trafficking or disasters, and persons below prescribed income limits. "
                            + "For official information and applications, visit NALSA or call the toll-free helpline 15100.",
                    "free-legal-aid",
                    "https://nalsa.gov.in",
                    List.of(
                            "What services are included in free legal aid?",
                            "How do I contact NALSA or KSLSA?",
                            "What is Article 39A of the Constitution?"
                    )
            ),
            new ChatRule(
                    "Filing an FIR & Zero FIR",
                    List.of("zero fir", "fir", "section 173", "bnss", "police complaint"),
                    "Under Section 173 of the Bharatiya Nagarik Suraksha Sanhita (BNSS), 2023, information "
                            + "relating to a cognizable offence can be recorded by any police station irrespective "
                            + "of territorial jurisdiction (commonly called a Zero FIR), and then forwarded to the "
                            + "police station having local jurisdiction for investigation.",
                    "know-your-rights",
                    "https://www.indiacode.nic.in",
                    List.of(
                            "What are my rights if arrested by police?",
                            "What is free legal aid?",
                            "Where can I find official legal-aid contacts?"
                    )
            ),
            new ChatRule(
                    "Rights Related to Police & Arrest Procedures",
                    List.of("police", "arrest", "arrested", "detention", "custody", "magistrate", "24 hours"),
                    "Under Article 22 of the Constitution of India, an arrested person has the right to be "
                            + "informed of the grounds of arrest as soon as possible, the right to consult and be "
                            + "defended by a legal practitioner of their choice, and the right to be produced before "
                            + "the nearest magistrate within 24 hours of arrest (excluding travel time).",
                    "know-your-rights",
                    "https://www.indiacode.nic.in",
                    List.of(
                            "What is Article 21 (Right to Life and Personal Liberty)?",
                            "What is free legal aid?",
                            "Where can I find official legal-aid contacts?"
                    )
            ),
            new ChatRule(
                    "Consumer Rights",
                    List.of("consumer", "defective", "refund", "product", "ecommerce", "e-commerce",
                            "unfair trade", "misleading advertisement"),
                    "Under the Consumer Protection Act, 2019, consumers have six core rights: the right to safety, "
                            + "to be informed, to choose, to be heard, to seek redressal, and to consumer education. "
                            + "Consumers can approach District, State, or National Consumer Disputes Redressal Commissions "
                            + "for defective goods, deficient services, e-commerce disputes, or unfair trade practices.",
                    "know-your-rights",
                    "https://www.indiacode.nic.in",
                    List.of(
                            "What are Fundamental Rights in India?",
                            "What is free legal aid?",
                            "Where can I read official Indian laws?"
                    )
            ),
            new ChatRule(
                    "Women's Rights",
                    List.of("women", "woman", "domestic violence", "protection order", "residence order", "abuse"),
                    "The Protection of Women from Domestic Violence Act, 2005 provides civil remedies for women "
                            + "facing physical, emotional, verbal, sexual, or economic abuse in a domestic relationship. "
                            + "Magistrates can issue Protection Orders, Residence Orders, and Monetary Relief. "
                            + "Additionally, women are listed under Section 12 of the Legal Services Authorities Act, 1987 "
                            + "as a category entitled to free legal services.",
                    "know-your-rights",
                    "https://nalsa.gov.in",
                    List.of(
                            "What is free legal aid?",
                            "What are Children's Rights under the RTE Act?",
                            "How do I contact NALSA or KSLSA?"
                    )
            ),
            new ChatRule(
                    "Children's Rights",
                    List.of("child", "children", "education", "rte", "school", "14 years", "minor"),
                    "Under Article 21A of the Constitution and the Right of Children to Free and Compulsory "
                            + "Education (RTE) Act, 2009, every child aged 6 to 14 years has a fundamental right to "
                            + "free and compulsory elementary education. The Act prohibits capitation fees, admission "
                            + "screening procedures, and physical punishment or mental harassment.",
                    "know-your-rights",
                    "https://www.indiacode.nic.in",
                    List.of(
                            "What are Fundamental Rights in India?",
                            "What is free legal aid?",
                            "What are Workers' Rights?"
                    )
            ),
            new ChatRule(
                    "Senior Citizens' Rights",
                    List.of("senior", "elder", "elderly", "parents", "maintenance", "old age"),
                    "The Maintenance and Welfare of Parents and Senior Citizens Act, 2007 places a legal obligation "
                            + "on children and specified relatives to maintain parents and senior citizens so they can "
                            + "lead a normal life. It establishes Maintenance Tribunals for speedy claims and protects "
                            + "senior citizens when property is transferred on the condition of providing care.",
                    "know-your-rights",
                    "https://www.indiacode.nic.in",
                    List.of(
                            "What is free legal aid?",
                            "What are Fundamental Rights in India?",
                            "Where can I find official legal-aid contacts?"
                    )
            ),
            new ChatRule(
                    "Workers' Rights",
                    List.of("worker", "workers", "labour", "labor", "wage", "wages", "minimum wage", "bonus"),
                    "The Code on Wages, 2019 consolidates four central labour laws (Minimum Wages Act, 1948; "
                            + "Payment of Wages Act, 1936; Payment of Bonus Act, 1965; and Equal Remuneration Act, 1976) "
                            + "to extend minimum wage and timely wage payment protections across organised and unorganised sectors.",
                    "know-your-rights",
                    "https://www.indiacode.nic.in",
                    List.of(
                            "What is free legal aid?",
                            "What are Consumer Rights?",
                            "Where can I read official Indian laws?"
                    )
            ),
            new ChatRule(
                    "Fundamental Rights",
                    List.of("fundamental", "article 21", "article 14", "article 19", "article 39a",
                            "constitution", "liberty", "equality", "dignity"),
                    "Part III of the Constitution of India guarantees Fundamental Rights such as equality before law "
                            + "(Article 14) and protection of life and personal liberty (Article 21). In addition, "
                            + "Article 39A directs the State to promote equal justice and provide free legal aid so no "
                            + "citizen is denied justice due to economic or other disabilities.",
                    "know-your-rights",
                    "https://www.indiacode.nic.in",
                    List.of(
                            "What are my rights if arrested by police?",
                            "What is free legal aid?",
                            "What are Children's Rights under the RTE Act?"
                    )
            ),
            new ChatRule(
                    "Official Resources & Contacts",
                    List.of("resource", "resources", "contact", "india code", "department of justice",
                            "doj", "website", "portal", "helpline", "phone", "address"),
                    "You can access verified official portals on our Contact & Resources page: "
                            + "NALSA (https://nalsa.gov.in, helpline 15100), Karnataka State Legal Services Authority "
                            + "(https://kslsa.kar.nic.in), District Legal Services Authorities (via NALSA), "
                            + "India Code (https://www.indiacode.nic.in), and the Department of Justice (https://doj.gov.in).",
                    "contact-resources",
                    "https://nalsa.gov.in",
                    List.of(
                            "What is free legal aid?",
                            "Where can I read official Indian laws?",
                            "What are Fundamental Rights in India?"
                    )
            ),
            new ChatRule(
                    "Greeting",
                    List.of("hello", "hi", "hey", "namaste", "good morning", "good afternoon", "good evening"),
                    "Hello! I am the Legal Aid & Rights Awareness information assistant. I can share general, "
                            + "verified awareness information about basic rights in India, free legal aid through NALSA, "
                            + "and official government portals. Try asking one of the suggested questions below.",
                    "home",
                    "https://nalsa.gov.in",
                    DEFAULT_SUGGESTIONS
            )
    );

    public ChatbotResponse generateReply(String rawMessage) {
        String normalized = rawMessage.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9\\s-]", " ")
                .replaceAll("\\s+", " ")
                .trim();

        for (ChatRule rule : RULES) {
            if (matchesAnyKeyword(normalized, rule.keywords())) {
                return new ChatbotResponse(
                        rule.reply(),
                        rule.topic(),
                        DISCLAIMER,
                        rule.suggestedQuestions(),
                        rule.relatedPage(),
                        rule.officialSourceUrl()
                );
            }
        }

        return new ChatbotResponse(
                "I could not find an exact topic match for your question. I can share general awareness "
                        + "information on Fundamental Rights, Consumer Rights, Women's Rights, Children's Rights, "
                        + "Senior Citizens' Rights, Workers' Rights, police arrest safeguards, free legal aid (NALSA), "
                        + "and official government resources.",
                "General Information",
                DISCLAIMER,
                DEFAULT_SUGGESTIONS,
                "faq",
                "https://nalsa.gov.in"
        );
    }

    private boolean matchesAnyKeyword(String normalizedMessage, List<String> keywords) {
        for (String keyword : keywords) {
            if (keyword.contains(" ")) {
                if (normalizedMessage.contains(keyword)) {
                    return true;
                }
            } else {
                String padded = " " + normalizedMessage + " ";
                if (padded.contains(" " + keyword + " ")) {
                    return true;
                }
            }
        }
        return false;
    }

    private record ChatRule(
            String topic,
            List<String> keywords,
            String reply,
            String relatedPage,
            String officialSourceUrl,
            List<String> suggestedQuestions) {
    }
}
