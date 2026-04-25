package com.pratistha.config;

import com.pratistha.entity.Admin;
import com.pratistha.entity.Blog;
import com.pratistha.repository.AdminRepository;
import com.pratistha.repository.BlogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final AdminRepository adminRepository;
    private final BlogRepository blogRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Seed admin
        if (adminRepository.count() == 0) {
            Admin admin = Admin.builder()
                    .email("admin@pratistha.com")
                    .password(passwordEncoder.encode("admin123"))
                    .build();
            adminRepository.save(admin);
            log.info("Default admin created: admin@pratistha.com / admin123");
        }

        // Seed sample blogs
        if (blogRepository.count() == 0) {
            Blog blog1 = Blog.builder()
                    .title("The Science Behind Organic Plant Care")
                    .slug("science-behind-organic-plant-care")
                    .description("Discover how organic methods create healthier plants and a sustainable environment for your garden.")
                    .image("https://images.unsplash.com/photo-1416879595882-3373a0480b5b?w=800")
                    .content("<h2>Understanding Organic Plant Care</h2><p>Organic plant care is more than just avoiding synthetic chemicals. It's a holistic approach to gardening that works with nature rather than against it.</p><h3>The Benefits of Going Organic</h3><p>When you choose organic methods, you're investing in the long-term health of your soil, plants, and the broader ecosystem. Organic practices improve soil structure, increase biodiversity, and produce healthier, more resilient plants.</p><h3>Key Organic Practices</h3><ul><li><strong>Composting</strong>: Transform kitchen and garden waste into nutrient-rich soil amendments</li><li><strong>Companion Planting</strong>: Use plant relationships to naturally deter pests</li><li><strong>Mulching</strong>: Retain moisture and suppress weeds naturally</li><li><strong>Biological Pest Control</strong>: Encourage beneficial insects to manage pest populations</li></ul><p>At Pratistha Life Care, we specialize in providing organic solutions that transform your green spaces into thriving ecosystems.</p>")
                    .build();

            Blog blog2 = Blog.builder()
                    .title("Transform Your Garden: Before & After Stories")
                    .slug("transform-your-garden-before-after")
                    .description("Real transformation stories from our clients showcasing the power of professional plant care services.")
                    .image("https://images.unsplash.com/photo-1585320806297-9794b3e4eeae?w=800")
                    .content("<h2>Garden Transformation Stories</h2><p>Nothing speaks louder than results. Here are some incredible transformations we've achieved for our clients.</p><h3>Residential Garden Revival</h3><p>A suburban home with a neglected backyard was transformed into a lush paradise within 3 months. Our team implemented a comprehensive plan including soil rehabilitation, strategic planting, and an automated irrigation system.</p><h3>Corporate Green Space</h3><p>An office building's barren terrace was converted into a productive rooftop garden. The space now features native plants, a small vegetable garden, and seating areas surrounded by greenery.</p><p>Every space has potential. Let Pratistha Life Care help you unlock yours.</p>")
                    .build();

            Blog blog3 = Blog.builder()
                    .title("Seasonal Plant Care: A Complete Guide")
                    .slug("seasonal-plant-care-guide")
                    .description("Learn how to care for your plants through every season with expert tips from Pratistha Life Care.")
                    .image("https://images.unsplash.com/photo-1523348837708-15d4a09cfac2?w=800")
                    .content("<h2>Seasonal Plant Care Guide</h2><p>Each season brings unique challenges and opportunities for your garden. Understanding these seasonal needs is key to maintaining a thriving green space year-round.</p><h3>Spring: Renewal & Growth</h3><p>Spring is the time for new beginnings. Start by pruning dead branches, preparing soil with compost, and planting new additions to your garden.</p><h3>Summer: Protection & Hydration</h3><p>Hot months require extra attention to watering schedules, mulching to retain moisture, and protecting sensitive plants from harsh sun.</p><h3>Autumn: Preparation & Harvest</h3><p>Fall is perfect for planting perennials, collecting seeds, and preparing your garden beds for winter dormancy.</p><h3>Winter: Rest & Planning</h3><p>Use the quiet months to plan next year's garden, maintain tools, and protect sensitive plants from frost.</p><p>Contact Pratistha Life Care for personalized seasonal care plans tailored to your specific garden needs.</p>")
                    .build();

            Blog blog4 = Blog.builder()
                    .title("Indoor Plants: Bringing Nature Inside")
                    .slug("indoor-plants-bringing-nature-inside")
                    .description("Explore the best indoor plants for purifying air and enhancing your living space aesthetics.")
                    .image("https://images.unsplash.com/photo-1463936575829-25148e1db1b8?w=800")
                    .content("<h2>The Power of Indoor Plants</h2><p>Indoor plants do more than just beautify your space—they purify air, reduce stress, and boost productivity.</p><h3>Top Air-Purifying Plants</h3><ul><li><strong>Snake Plant</strong>: Nearly indestructible and excellent at filtering toxins</li><li><strong>Peace Lily</strong>: Beautiful blooms and superior air purification</li><li><strong>Pothos</strong>: Trailing beauty that thrives in low light</li><li><strong>Spider Plant</strong>: Fast-growing and great for beginners</li></ul><h3>Indoor Plant Care Tips</h3><p>Most indoor plants thrive with indirect light, moderate watering, and occasional fertilization. The key is consistency—establish a routine and stick to it.</p><p>Visit Pratistha Life Care for curated indoor plant collections and expert care guidance.</p>")
                    .build();

            blogRepository.save(blog1);
            blogRepository.save(blog2);
            blogRepository.save(blog3);
            blogRepository.save(blog4);
            log.info("Sample blogs seeded successfully");
        }
    }
}
