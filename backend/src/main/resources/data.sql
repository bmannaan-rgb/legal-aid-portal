-- =============================================================================
-- Sample Seed Data for Legal Aid & Rights Awareness Portal (India)
-- All legal provisions, organisations, and URLs are sourced from verified
-- official Indian portals (Constitution of India / India Code, NALSA, KSLSA, DoJ).
-- Uses INSERT IGNORE with explicit IDs so repeated application startups remain safe.
-- =============================================================================

-- 1. Legal Rights (legal_rights)
INSERT IGNORE INTO legal_rights (
    id, title, category, short_description, detailed_explanation,
    relevant_legal_provision, official_source_name, official_source_url
) VALUES
(1,
 'Protection of Life and Personal Liberty',
 'Fundamental Rights',
 'No person shall be deprived of life or personal liberty except according to procedure established by law.',
 'Article 21 of the Constitution of India guarantees protection of life and personal liberty to both citizens and non-citizens. Through judicial interpretation, the Supreme Court has recognised that life includes living with human dignity, encompassing access to clean environment, health, privacy, and fair legal procedure.',
 'Constitution of India, Article 21',
 'India Code (Constitution of India)',
 'https://www.indiacode.nic.in'),

(2,
 'Equal Justice and Free Legal Aid',
 'Fundamental Rights',
 'The State shall promote equal justice and provide free legal aid so no citizen is denied justice due to economic or other disabilities.',
 'Added by the 42nd Constitutional Amendment Act, 1976, Article 39A is a Directive Principle of State Policy directing the State to ensure that the legal system promotes justice on a basis of equal opportunity and provides free legal aid through suitable legislation and schemes.',
 'Constitution of India, Article 39A',
 'India Code (Constitution of India)',
 'https://www.indiacode.nic.in'),

(3,
 'Six Core Consumer Rights and Redressal',
 'Consumer Rights',
 'Consumers are protected against defective goods, deficient services, unfair trade practices, and misleading advertisements.',
 'The Consumer Protection Act, 2019 protects six core consumer rights: the right to safety, right to be informed, right to choose, right to be heard, right to seek redressal, and right to consumer education. It covers e-commerce transactions and establishes District, State, and National Consumer Disputes Redressal Commissions as well as the Central Consumer Protection Authority (CCPA).',
 'Consumer Protection Act, 2019',
 'Department of Consumer Affairs / India Code',
 'https://www.indiacode.nic.in'),

(4,
 'Protection of Women from Domestic Violence',
 'Women''s Rights',
 'Provides civil remedies including protection orders, residence orders, and monetary relief for women facing domestic abuse.',
 'The Protection of Women from Domestic Violence Act, 2005 is a civil law protecting women from physical, emotional, verbal, sexual, and economic abuse within a domestic relationship or shared household. Magistrates can grant Protection Orders, Residence Orders preventing eviction, and Monetary Relief, with support from Protection Officers and shelter homes.',
 'Protection of Women from Domestic Violence Act, 2005',
 'India Code',
 'https://www.indiacode.nic.in'),

(5,
 'Right to Free and Compulsory Elementary Education',
 'Children''s Rights',
 'Every child aged 6 to 14 years has a fundamental right to free and compulsory elementary education.',
 'Implementing Article 21A of the Constitution, the Right of Children to Free and Compulsory Education (RTE) Act, 2009 mandates free and compulsory education for children aged 6 to 14. It prohibits capitation fees, admission screening procedures, and physical punishment or mental harassment, and requires private unaided schools to reserve at least 25% of seats for disadvantaged and economically weaker sections.',
 'Constitution of India, Article 21A & RTE Act, 2009',
 'India Code',
 'https://www.indiacode.nic.in'),

(6,
 'Maintenance and Welfare of Parents and Senior Citizens',
 'Senior Citizens'' Rights',
 'Places a legal obligation on children and specified relatives to maintain parents and senior citizens.',
 'The Maintenance and Welfare of Parents and Senior Citizens Act, 2007 establishes Maintenance Tribunals for a speedy and cost-effective process to claim maintenance. It also includes safeguards declaring certain property transfers voidable if the transferee refuses to provide basic amenities and physical care as agreed.',
 'Maintenance and Welfare of Parents and Senior Citizens Act, 2007',
 'India Code',
 'https://www.indiacode.nic.in'),

(7,
 'Minimum Wages and Timely Wage Payment',
 'Workers'' Rights',
 'Consolidates laws on minimum wages, floor wages, timely payment, and equal remuneration across sectors.',
 'The Code on Wages, 2019 consolidates four central labour enactments: the Minimum Wages Act, 1948; Payment of Wages Act, 1936; Payment of Bonus Act, 1965; and Equal Remuneration Act, 1976. It extends statutory minimum wage protections across both organised and unorganised sectors and provides for a national floor wage below which state minimum wages cannot be fixed.',
 'Code on Wages, 2019 (Act No. 29 of 2019)',
 'India Code',
 'https://www.indiacode.nic.in'),

(8,
 'Safeguards Against Arbitrary Arrest and Detention',
 'Rights related to police and legal procedures',
 'Arrested persons have the right to know the grounds of arrest, consult a lawyer, and be produced before a magistrate within 24 hours.',
 'Article 22 of the Constitution of India provides essential procedural safeguards upon arrest: the right to be informed of the grounds of arrest as soon as possible, the right to consult and be defended by a legal practitioner of one''s choice, and the right to be produced before the nearest magistrate within 24 hours of arrest (excluding journey time).',
 'Constitution of India, Article 22',
 'India Code (Constitution of India)',
 'https://www.indiacode.nic.in'),

(9,
 'Right to Equality and Non-Discrimination',
 'Fundamental Rights',
 'Every person is equal before the law, and the State cannot discriminate unfairly based on religion, race, caste, sex, or place of birth.',
 'Article 14 of the Constitution of India guarantees equality before the law and equal protection of the laws within India. Article 15 prohibits the State from discriminating against any citizen solely on grounds of religion, race, caste, sex, or place of birth. Articles 16 to 18 further safeguard equality of opportunity in public employment and abolish untouchability and titles.',
 'Constitution of India, Articles 14, 15, 16, 17, and 18',
 'India Code (Constitution of India)',
 'https://www.indiacode.nic.in'),

(10,
 'Safe Workplace and Equal Opportunity Safeguards (POSH Act)',
 'Women''s Rights',
 'Requires workplaces to prevent and address sexual harassment and supports equal treatment and safety at work.',
 'The Sexual Harassment of Women at Workplace (Prevention, Prohibition and Redressal) Act, 2013 mandates Internal Complaints Committees (ICC) at workplaces with 10 or more employees and Local Committees at the district level for smaller or unorganised workplaces, ensuring confidential and time-bound inquiry.',
 'Sexual Harassment of Women at Workplace (Prevention, Prohibition and Redressal) Act, 2013',
 'India Code (Central Acts)',
 'https://www.indiacode.nic.in'),

(11,
 'Protection Against Child Labour and Abuse',
 'Children''s Rights',
 'Prohibits hazardous child employment below 14 years and provides strict statutory safeguards for child safety and protection.',
 'Article 24 of the Constitution prohibits employing children below 14 years in factories, mines, or hazardous occupations. Statutory frameworks including the POCSO Act, 2012 and the Juvenile Justice (Care and Protection of Children) Act, 2015 protect children from sexual offences, abuse, exploitation, and neglect.',
 'Constitution of India, Article 24; POCSO Act, 2012; Juvenile Justice Act, 2015',
 'India Code (Central Acts)',
 'https://www.indiacode.nic.in'),

(12,
 'Filing an FIR and Zero FIR',
 'Rights related to police and legal procedures',
 'Allows victims of cognizable offences to report a crime at any police station, regardless of where the incident occurred.',
 'Under Section 173 of the Bharatiya Nagarik Suraksha Sanhita (BNSS), 2023, information relating to a cognizable offence can be recorded by any police station irrespective of territorial jurisdiction (commonly called a Zero FIR), and then transferred to the police station having local jurisdiction for investigation.',
 'Bharatiya Nagarik Suraksha Sanhita (BNSS), 2023 — Section 173',
 'India Code (BNSS 2023)',
 'https://www.indiacode.nic.in');

-- 2. Free Legal Aid Services (legal_aid_services)
INSERT IGNORE INTO legal_aid_services (
    id, title, description, available_services, general_eligibility_info,
    application_guidance, official_source, official_source_url
) VALUES
(1,
 'Free Legal Aid under NALSA (Legal Services Authorities Act, 1987)',
 'The National Legal Services Authority (NALSA) is the statutory apex body constituted under the Legal Services Authorities Act, 1987 to implement free legal aid programmes across India through State (SLSA) and District (DLSA) Legal Services Authorities.',
 'Provision of an advocate to represent cases in courts, tribunals, or authorities; payment of process fees, drafting fees, translation charges, and court-related expenses; supply of certified copies of judgments, orders, and paper books; and legal advice on civil, criminal, or administrative matters.',
 'Under Section 12 of the Legal Services Authorities Act, 1987, general categories entitled to free legal services include: members of Scheduled Castes or Scheduled Tribes; victims of human trafficking or begar; women and children; persons with disabilities; victims of mass disasters, ethnic violence, caste atrocities, floods, droughts, earthquakes, or industrial disasters; industrial workmen; persons in custody (including protective or juvenile homes); and persons with annual income below the threshold notified by the respective Central or State Government. Official eligibility is verified only by the concerned Legal Services Authority.',
 'Applicants can apply directly through the official NALSA portal, visit the nearest District Legal Services Authority (DLSA) at the District Courts Complex, or call the pan-India toll-free helpline 15100 for guidance.',
 'National Legal Services Authority (NALSA)',
 'https://nalsa.gov.in'),

(2,
 'Lok Adalat (Alternative Dispute Resolution)',
 'Lok Adalats are statutory forums organised by Legal Services Authorities under the Legal Services Authorities Act, 1987 to settle pending or pre-litigation disputes amicably through compromise.',
 'Amicable settlement of compoundable criminal cases, civil disputes, motor accident claims, family disputes, and pre-litigation matters without court fees; awards passed by a Lok Adalat are deemed to be a decree of a civil court and are final and binding.',
 'Available to citizens who voluntarily opt for amicable settlement of eligible pending or pre-litigation disputes through State, District, or Taluk Legal Services Authorities.',
 'Contact the nearest District Legal Services Authority (DLSA) or Taluk Legal Services Committee, or check National Lok Adalat schedules published on the NALSA website.',
 'National Legal Services Authority (NALSA)',
 'https://nalsa.gov.in'),

(3,
 'NALSA Toll-Free Helpline 15100',
 'A pan-India toll-free legal aid helpline operating via an Interactive Voice Response System (IVRS) in multiple regional languages.',
 'Connects callers seeking general legal aid guidance and assistance directly to their respective State Legal Services Authority (SLSA) or District Legal Services Authority (DLSA).',
 'Accessible to any member of the public seeking information on free legal aid services and State or District Legal Services Authorities.',
 'Dial 15100 from a phone in India to follow the regional language prompts and reach the concerned Legal Services Authority.',
 'National Legal Services Authority (NALSA)',
 'https://nalsa.gov.in'),

(4,
 'Tele-Law and Nyaya Bandhu (Department of Justice)',
 'Access-to-justice initiatives implemented by the Department of Justice, Ministry of Law and Justice, Government of India, in collaboration with NALSA.',
 'Tele-Law facilitates pre-litigation legal advice through Common Service Centres (CSCs), while Nyaya Bandhu facilitates pro bono legal services connecting registered applicants with volunteer advocates.',
 'General availability follows the official guidelines and eligibility categories notified by the Department of Justice and the Legal Services Authorities Act, 1987.',
 'Visit the official Department of Justice website or the Nyaya Bandhu portal for official registration procedures and guidelines.',
 'Department of Justice, Government of India',
 'https://doj.gov.in');

-- 3. Official Resources (official_resources)
INSERT IGNORE INTO official_resources (
    id, organisation_name, description, official_website_url, contact_details, location, source
) VALUES
(1,
 'National Legal Services Authority (NALSA)',
 'Apex statutory body constituted under the Legal Services Authorities Act, 1987 to lay down policies, monitor legal aid programmes, and organise Lok Adalats across India.',
 'https://nalsa.gov.in',
 'National Toll-Free Legal Aid Helpline: 15100',
 'New Delhi, India',
 'National Legal Services Authority (NALSA)'),

(2,
 'Karnataka State Legal Services Authority (KSLSA)',
 'State-level statutory authority implementing free legal services, legal awareness programmes, and Lok Adalats in Karnataka.',
 'https://kslsa.kar.nic.in',
 'Toll-Free Helpline: 15100 | Member Secretary: 080-22111714 | Deputy Secretary: 080-22111716 | Assistant Secretary: 080-22111730',
 '1st Floor, Nyaya Degula Building, H. Siddaiah Road, Bengaluru - 560 027, Karnataka',
 'Karnataka State Legal Services Authority'),

(3,
 'District Legal Services Authorities (DLSAs)',
 'District-level statutory bodies constituted in every district under the Legal Services Authorities Act, 1987 to deliver free legal aid, run legal aid clinics, and conduct Lok Adalats.',
 'https://nalsa.gov.in',
 'National Toll-Free Legal Aid Helpline: 15100 (connects callers to respective SLSA/DLSA)',
 'District Courts Complex in respective districts across India',
 'National Legal Services Authority (NALSA)'),

(4,
 'India Code',
 'Official digital repository maintained by the Legislative Department, Ministry of Law and Justice, hosting Central, State, and Union Territory Acts, Bare Acts, and Rules.',
 'https://www.indiacode.nic.in',
 NULL,
 'Ministry of Law and Justice, Government of India',
 'India Code Official Portal'),

(5,
 'Department of Justice',
 'Department under the Ministry of Law and Justice, Government of India, responsible for judicial administration, access-to-justice initiatives, Tele-Law, and Nyaya Bandhu.',
 'https://doj.gov.in',
 NULL,
 'Ministry of Law and Justice, Government of India',
 'Department of Justice Official Portal'),

(6,
 'National Consumer Helpline (NCH)',
 'Portal under the Department of Consumer Affairs (INGRAM) enabling consumers to register grievances regarding defective goods, e-commerce, and deficient services.',
 'https://consumerhelpline.gov.in/',
 'Official Online Grievance Portal: https://consumerhelpline.gov.in/',
 'Department of Consumer Affairs, Government of India',
 'National Consumer Helpline'),

(7,
 'National Commission for Women (NCW)',
 'Apex statutory body dedicated to safeguarding constitutional and legal rights of women and addressing complaints of rights violations.',
 'https://ncw.nic.in/',
 'Official Portal: https://ncw.nic.in/ (Complaints portal: https://ncwapps.nic.in/)',
 'New Delhi, India',
 'National Commission for Women'),

(8,
 'National Commission for Protection of Child Rights (NCPCR)',
 'Statutory body under the Ministry of Women and Child Development ensuring laws and policies uphold child rights under the Constitution, RTE, POCSO, and Juvenile Justice Acts.',
 'https://ncpcr.gov.in/',
 'Official Portal: https://ncpcr.gov.in/',
 'New Delhi, India',
 'National Commission for Protection of Child Rights');

-- 4. Frequently Asked Questions (faqs)
INSERT IGNORE INTO faqs (id, question, answer, category) VALUES
(1,
 'What is free legal aid?',
 'Free legal aid means providing legal advice, court representation by an advocate, and payment of related court fees or document charges free of cost to eligible persons under the Legal Services Authorities Act, 1987.',
 'Free Legal Aid'),

(2,
 'Who can generally receive free legal aid under Section 12 of the Legal Services Authorities Act, 1987?',
 'Section 12 lists general categories such as women, children, members of Scheduled Castes or Scheduled Tribes, persons with disabilities, industrial workmen, persons in custody, victims of human trafficking or disasters, and persons below notified income limits. Only an official Legal Services Authority can verify eligibility.',
 'Free Legal Aid'),

(3,
 'Does this portal decide my legal-aid eligibility or connect me to a lawyer?',
 'No. This portal is strictly an educational and public awareness platform. It does not determine individual eligibility, give personalised legal advice, or directly connect users with lawyers. For official help, visit NALSA (https://nalsa.gov.in) or call 15100.',
 'About Portal'),

(4,
 'What is the NALSA toll-free helpline number?',
 'The pan-India toll-free legal aid helpline number is 15100. It supports multiple regional languages and routes callers to their State or District Legal Services Authority.',
 'Free Legal Aid'),

(5,
 'What is a Lok Adalat?',
 'A Lok Adalat is a forum organised under the Legal Services Authorities Act, 1987 where pending or pre-litigation disputes are settled peacefully by mutual agreement without court fees.',
 'Free Legal Aid'),

(6,
 'What basic rights does an arrested person have under the Constitution of India?',
 'Under Article 22 of the Constitution, an arrested person has the right to be informed of the reason for arrest, the right to consult a lawyer of their choice, and the right to be brought before a magistrate within 24 hours of arrest.',
 'Legal Rights'),

(7,
 'How are consumers protected in India?',
 'The Consumer Protection Act, 2019 protects buyers against defective products, poor services, unfair trade practices, and online shopping disputes through Consumer Disputes Redressal Commissions at District, State, and National levels.',
 'Legal Rights'),

(8,
 'Where can I read the official text of Indian laws?',
 'You can read official Central and State Acts on the Government of India''s India Code portal at https://www.indiacode.nic.in.',
 'Official Resources'),

(9,
 'What is a Zero FIR?',
 'A Zero FIR allows any police station to record a First Information Report for a cognizable offence regardless of where the crime happened (codified under Section 173 of the BNSS, 2023). The receiving station then forwards it to the police station with territorial jurisdiction.',
 'Legal Rights'),

(10,
 'What is the difference between legal information and legal advice?',
 'Legal information explains general laws, rights, and official procedures in plain language for anyone to learn from—which is what this portal provides. Legal advice applies specific laws to an individual''s personal facts and recommends a legal strategy; only a qualified advocate or authorised legal professional can provide legal advice.',
 'About Portal');
