package com.ume.petsalon.config;

import com.ume.petsalon.entity.Brand;
import com.ume.petsalon.entity.Category;
import com.ume.petsalon.entity.Product;
import com.ume.petsalon.entity.ServiceCategory;
import com.ume.petsalon.entity.ServiceEntity;
import com.ume.petsalon.entity.User;
import com.ume.petsalon.entity.Staff;
import com.ume.petsalon.entity.Promotion;
import com.ume.petsalon.entity.Contact;
import com.ume.petsalon.entity.Review;
import com.ume.petsalon.repository.BrandRepository;
import com.ume.petsalon.repository.CategoryRepository;
import com.ume.petsalon.repository.ProductRepository;
import com.ume.petsalon.repository.ServiceCategoryRepository;
import com.ume.petsalon.repository.ServiceRepository;
import com.ume.petsalon.repository.UserRepository;
import com.ume.petsalon.repository.StaffRepository;
import com.ume.petsalon.repository.PromotionRepository;
import com.ume.petsalon.repository.ContactRepository;
import com.ume.petsalon.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
        private final UserRepository userRepository;
        private final PasswordEncoder passwordEncoder;
        private final CategoryRepository categoryRepository;
        private final BrandRepository brandRepository;
        private final ProductRepository productRepository;
        private final ServiceCategoryRepository serviceCategoryRepository;
        private final ServiceRepository serviceRepository;
        private final StaffRepository staffRepository;
        private final PromotionRepository promotionRepository;
        private final ContactRepository contactRepository;
        private final ReviewRepository reviewRepository;

        @Override
        public void run(String... args) {
                seedUsers();
                seedCategories();
                seedBrands();
                seedProducts();
                seedServiceCategories();
                seedServices();
                seedStaff();
                seedPromotions();
                seedContacts();
                seedReviews();
        }

        private void seedUsers() {
                if (userRepository.findByEmail("admin@ume.vn").isEmpty()) {
                        User admin = User.builder()
                                        .email("admin@ume.vn")
                                        .password(passwordEncoder.encode("admin123"))
                                        .fullName("Admin UME")
                                        .role(User.Role.ADMIN)
                                        .phoneNumber("0123456789")
                                        .build();
                        userRepository.save(admin);
                        System.out.println(">>> Seeded admin account: admin@ume.vn / admin123");
                }

                if (userRepository.findByEmail("staff@ume.vn").isEmpty()) {
                        User staff = User.builder()
                                        .email("staff@ume.vn")
                                        .password(passwordEncoder.encode("staff123"))
                                        .fullName("Staff UME")
                                        .role(User.Role.STAFF)
                                        .phoneNumber("0987654321")
                                        .build();
                        userRepository.save(staff);
                        System.out.println(">>> Seeded staff account: staff@ume.vn / staff123");
                }

                if (userRepository.findByEmail("bezubts@gmail.com").isEmpty()) {
                        User admin2 = User.builder()
                                        .email("bezubts@gmail.com")
                                        .password(passwordEncoder.encode("@Yasuo123"))
                                        .fullName("Admin Bezubts")
                                        .role(User.Role.ADMIN)
                                        .phoneNumber("0000000000")
                                        .build();
                        userRepository.save(admin2);
                        System.out.println(">>> Seeded admin account: bezubts@gmail.com");
                }
        }

        private void seedCategories() {
                if (categoryRepository.count() >= 8)
                        return;

                saveCategoryIfMissing(Category.builder()
                                .name("Tắm gội & Vệ sinh").slug("tam-goi-ve-sinh")
                                .description("Sữa tắm, dầu gội, xịt khử mùi cho thú cưng")
                                .imageUrl("https://images.unsplash.com/photo-1583511655857-d19b40a7a54e?w=400&q=80")
                                .displayOrder(1).build());

                saveCategoryIfMissing(Category.builder()
                                .name("Thức ăn & Dinh dưỡng").slug("thuc-an-dinh-duong")
                                .description("Thức ăn hạt, pate, snack, vitamin cho thú cưng")
                                .imageUrl("https://images.unsplash.com/photo-1601758125946-6ec2ef64daf8?w=400&q=80")
                                .displayOrder(2).build());

                saveCategoryIfMissing(Category.builder()
                                .name("Phụ kiện & Đồ chơi").slug("phu-kien-do-choi")
                                .description("Vòng cổ, dây dắt, đồ chơi, chuồng, bát ăn")
                                .imageUrl("https://images.unsplash.com/photo-1587300003388-59208cc962cb?w=400&q=80")
                                .displayOrder(3).build());

                saveCategoryIfMissing(Category.builder()
                                .name("Thuốc & Sức khỏe").slug("thuoc-suc-khoe")
                                .description("Thuốc nhỏ tai, thuốc xổ giun, vitamin tổng hợp")
                                .imageUrl("https://images.unsplash.com/photo-1576671081837-49000212a370?w=400&q=80")
                                .displayOrder(4).build());

                saveCategoryIfMissing(Category.builder()
                                .name("Quần áo & Thời trang").slug("quan-ao-thoi-trang")
                                .description("Áo, váy, giày, mũ cho chó mèo")
                                .imageUrl("https://images.unsplash.com/photo-1548199973-03cce0bbc87b?w=400&q=80")
                                .displayOrder(5).build());

                saveCategoryIfMissing(Category.builder()
                                .name("Chuồng & Nhà ở").slug("chuong-nha-o")
                                .description("Chuồng, lồng, nhà ngủ và ổ nệm cho thú cưng")
                                .imageUrl("https://images.unsplash.com/photo-1517849845537-4d257902454a?w=400&q=80")
                                .displayOrder(6).build());

                saveCategoryIfMissing(Category.builder()
                                .name("Vận chuyển & Du lịch").slug("van-chuyen-du-lich")
                                .description("Túi xách, balo, xe đẩy và phụ kiện di chuyển cho thú cưng")
                                .imageUrl("https://images.unsplash.com/photo-1518717758536-85ae29035b6d?w=400&q=80")
                                .displayOrder(7).build());

                saveCategoryIfMissing(Category.builder()
                                .name("Huấn luyện & Vệ sinh hành vi").slug("huan-luyen-ve-sinh-hanh-vi")
                                .description("Bỉm, khay vệ sinh, xịt hướng dẫn và dụng cụ huấn luyện")
                                .imageUrl("https://images.unsplash.com/photo-1587300003388-59208cc962cb?w=400&q=80")
                                .displayOrder(8).build());

                System.out.println(">>> Seeded product categories up to 8 items");
        }


        private void seedServiceCategories() {

                saveServiceCategoryIfMissing(ServiceCategory.builder()
                                .name("Chăm sóc sức khỏe")
                                .description("Khám sức khỏe, tiêm phòng và tư vấn định kỳ cho thú cưng")
                                .imageUrl("/images/services/kham-suc-khoe-tong-quat.png")
                                .build());

                saveServiceCategoryIfMissing(ServiceCategory.builder()
                                .name("Grooming")
                                .description("Cắt tỉa lông, cắt móng và vệ sinh tai chuyên nghiệp")
                                .imageUrl("/images/services/cat-tia-long-cho.png")
                                .build());

                saveServiceCategoryIfMissing(ServiceCategory.builder()
                                .name("Spa & Thư giãn")
                                .description("Spa, massage và thư giãn cho thú cưng")
                                .imageUrl("/images/services/spa-thu-gian.png")
                                .build());

                saveServiceCategoryIfMissing(ServiceCategory.builder()
                                .name("Tắm & Vệ sinh")
                                .description("Tắm sạch, sấy khô và khử mùi cho chó mèo")
                                .imageUrl("/images/services/tam-meo.png")
                                .build());

                saveServiceCategoryIfMissing(ServiceCategory.builder()
                                .name("Khách sạn thú cưng")
                                .description("Lưu trú ngắn hạn, chăm sóc và theo dõi thú cưng qua đêm")
                                .imageUrl("/images/services/spa-thu-gian.png")
                                .build());

                saveServiceCategoryIfMissing(ServiceCategory.builder()
                                .name("Huấn luyện cơ bản")
                                .description("Huấn luyện đi vệ sinh đúng chỗ, nghe lệnh và giao tiếp cơ bản")
                                .imageUrl("/images/services/cat-mong-ve-sinh-tai.png")
                                .build());

                saveServiceCategoryIfMissing(ServiceCategory.builder()
                                .name("Chăm sóc răng miệng")
                                .description("Vệ sinh răng miệng, khử mùi hôi và chăm sóc nướu cho thú cưng")
                                .imageUrl("/images/services/kham-suc-khoe-tong-quat.png")
                                .build());

                saveServiceCategoryIfMissing(ServiceCategory.builder()
                                .name("Dịch vụ tại nhà")
                                .description("Tắm gội, cắt tỉa và tư vấn chăm sóc tại nhà theo lịch hẹn")
                                .imageUrl("/images/services/tam-meo.png")
                                .build());

                System.out.println(">>> Seeded service categories up to 8 items");
        }

        private void seedServices() {
                if (serviceRepository.count() >= 16)
                        return;

                ServiceCategory health = serviceCategoryRepository.findByIsActiveTrue().stream()
                                .filter(c -> "Chăm sóc sức khỏe".equals(c.getName()))
                                .findFirst().orElse(null);
                ServiceCategory grooming = serviceCategoryRepository.findByIsActiveTrue().stream()
                                .filter(c -> "Grooming".equals(c.getName()))
                                .findFirst().orElse(null);
                ServiceCategory spa = serviceCategoryRepository.findByIsActiveTrue().stream()
                                .filter(c -> "Spa & Thư giãn".equals(c.getName()))
                                .findFirst().orElse(null);
                ServiceCategory bath = serviceCategoryRepository.findByIsActiveTrue().stream()
                                .filter(c -> "Tắm & Vệ sinh".equals(c.getName()))
                                .findFirst().orElse(null);

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Combo tắm + cắt tỉa mèo")
                                .description("Trọn gói tắm và cắt tỉa lông cho mèo")
                                .price(new BigDecimal("250000"))
                                .durationMinutes(30)
                                .imageUrl("/images/services/cat-tam-cat-tia-meo.png")
                                .category(bath)
                                .isFeatured(true)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Cắt móng + vệ sinh tai")
                                .description("Cắt móng và vệ sinh tai chuyên nghiệp")
                                .price(new BigDecimal("80000"))
                                .durationMinutes(30)
                                .imageUrl("/images/services/cat-mong-ve-sinh-tai.png")
                                .category(grooming)
                                .isFeatured(true)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Cắt tỉa lông chó")
                                .description("Cắt tỉa lông chuyên nghiệp cho chó, tạo kiểu theo yêu cầu")
                                .price(new BigDecimal("150000"))
                                .durationMinutes(30)
                                .imageUrl("/images/services/cat-tia-long-cho.png")
                                .category(grooming)
                                .isFeatured(true)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Cắt tỉa lông mèo")
                                .description("Cắt tỉa lông chuyên nghiệp cho mèo, nhẹ nhàng và an toàn")
                                .price(new BigDecimal("180000"))
                                .durationMinutes(30)
                                .imageUrl("/images/services/cat-tia-long-meo.png")
                                .category(grooming)
                                .isFeatured(true)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Khám sức khỏe tổng quát")
                                .description("Khám sức khỏe tổng quát cho thú cưng, tư vấn dinh dưỡng")
                                .price(new BigDecimal("200000"))
                                .durationMinutes(30)
                                .imageUrl("/images/services/kham-suc-khoe-tong-quat.png")
                                .category(health)
                                .isFeatured(false)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Spa thư giãn cho thú cưng")
                                .description("Dịch vụ spa cao cấp, massage thư giãn cho thú cưng")
                                .price(new BigDecimal("350000"))
                                .durationMinutes(30)
                                .imageUrl("/images/services/spa-thu-gian.png")
                                .category(spa)
                                .isFeatured(true)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Tiêm phòng vaccine")
                                .description("Tiêm phòng vaccine đầy đủ cho chó mèo")
                                .price(new BigDecimal("300000"))
                                .durationMinutes(30)
                                .imageUrl("/images/services/tiem-phong-vaccine.png")
                                .category(health)
                                .isFeatured(false)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Tư vấn dinh dưỡng định kỳ cho chó")
                                .description("Tư vấn dinh dưỡng định kỳ cho chó")
                                .price(new BigDecimal("100000"))
                                .durationMinutes(10)
                                .imageUrl("/images/services/tu-van-dinh-ky.png")
                                .category(health)
                                .isFeatured(false)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Tắm chó lớn (trên 10kg)")
                                .description("Tắm sạch, sấy khô cho chó trên 10kg")
                                .price(new BigDecimal("150000"))
                                .durationMinutes(30)
                                .imageUrl("/images/services/cat-tam-cho-lon.png")
                                .category(bath)
                                .isFeatured(false)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Tắm chó nhỏ (dưới 10kg)")
                                .description("Tắm sạch, sấy khô cho chó dưới 10kg")
                                .price(new BigDecimal("100000"))
                                .durationMinutes(30)
                                .imageUrl("/images/services/cat-tam-cho-nho.png")
                                .category(bath)
                                .isFeatured(false)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Tắm mèo")
                                .description("Tắm sạch, sấy khô cho mèo, dùng sữa tắm chuyên dụng")
                                .price(new BigDecimal("120000"))
                                .durationMinutes(30)
                                .imageUrl("/images/services/tam-meo.png")
                                .category(bath)
                                .isFeatured(false)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Đánh răng & khử mùi miệng")
                                .description("Làm sạch răng miệng, giảm mùi hôi và chăm sóc nướu")
                                .price(new BigDecimal("90000"))
                                .durationMinutes(20)
                                .imageUrl("/images/services/kham-suc-khoe-tong-quat.png")
                                .category(health)
                                .isFeatured(false)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Massage thư giãn toàn thân")
                                .description("Massage nhẹ nhàng giúp thú cưng thư giãn và giảm căng thẳng")
                                .price(new BigDecimal("180000"))
                                .durationMinutes(25)
                                .imageUrl("/images/services/spa-thu-gian.png")
                                .category(spa)
                                .isFeatured(false)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Vệ sinh răng miệng chuyên sâu")
                                .description("Chăm sóc răng miệng chuyên sâu cho chó mèo theo định kỳ")
                                .price(new BigDecimal("220000"))
                                .durationMinutes(35)
                                .imageUrl("/images/services/kham-suc-khoe-tong-quat.png")
                                .category(health)
                                .isFeatured(false)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Tắm dưỡng lông cao cấp")
                                .description("Tắm, ủ dưỡng và sấy tạo phồng giúp lông mềm mượt")
                                .price(new BigDecimal("190000"))
                                .durationMinutes(40)
                                .imageUrl("/images/services/tam-meo.png")
                                .category(bath)
                                .isFeatured(true)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                saveServiceIfMissing(ServiceEntity.builder()
                                .name("Combo grooming chó nhỏ")
                                .description("Tắm, sấy, cắt móng và vệ sinh tai cho chó nhỏ")
                                .price(new BigDecimal("230000"))
                                .durationMinutes(45)
                                .imageUrl("/images/services/cat-tia-long-cho.png")
                                .category(grooming)
                                .isFeatured(true)
                                .averageRating(0.0)
                                .totalReviews(0)
                                .build());

                System.out.println(">>> Seeded pet services up to 16 items");
        }

        private void seedBrands() {

                saveBrandIfMissing(Brand.builder().name("Bio Organic").slug("bio-organic")
                                .description("Thương hiệu sản phẩm hữu cơ tự nhiên cho thú cưng")
                                .logoUrl("https://via.placeholder.com/150x60/7c3aed/white?text=Bio+Organic").build());

                saveBrandIfMissing(Brand.builder().name("Royal Canin").slug("royal-canin")
                                .description("Thương hiệu thức ăn cao cấp hàng đầu thế giới")
                                .logoUrl("https://via.placeholder.com/150x60/b45309/white?text=Royal+Canin").build());

                saveBrandIfMissing(Brand.builder().name("PawLife").slug("pawlife")
                                .description("Sản phẩm chăm sóc thú cưng chất lượng cao")
                                .logoUrl("https://via.placeholder.com/150x60/059669/white?text=PawLife").build());

                saveBrandIfMissing(Brand.builder().name("PetLove").slug("petlove")
                                .description("Phụ kiện và đồ chơi thú cưng đa dạng")
                                .logoUrl("https://via.placeholder.com/150x60/db2777/white?text=PetLove").build());

                saveBrandIfMissing(Brand.builder().name("VetCare Plus").slug("vetcare-plus")
                                .description("Thiết bị và sản phẩm hỗ trợ chăm sóc sức khỏe thú cưng")
                                .logoUrl("https://via.placeholder.com/150x60/2563eb/white?text=VetCare+Plus").build());

                saveBrandIfMissing(Brand.builder().name("Happy Tails").slug("happy-tails")
                                .description("Đồ chơi, phụ kiện và sản phẩm giải trí cho thú cưng")
                                .logoUrl("https://via.placeholder.com/150x60/f59e0b/white?text=Happy+Tails").build());

                saveBrandIfMissing(Brand.builder().name("Nature Paw").slug("nature-paw")
                                .description("Thức ăn và sản phẩm thiên nhiên dành cho chó mèo")
                                .logoUrl("https://via.placeholder.com/150x60/16a34a/white?text=Nature+Paw").build());

                saveBrandIfMissing(Brand.builder().name("FurEver Care").slug("furever-care")
                                .description("Thương hiệu chăm sóc toàn diện cho thú cưng tại salon và tại nhà")
                                .logoUrl("https://via.placeholder.com/150x60/ec4899/white?text=FurEver+Care").build());

                System.out.println(">>> Seeded brands up to 8 items");
        }

        private void seedProducts() {
                if (productRepository.count() > 0)
                        return;

                Category tamGoi = categoryRepository.findBySlug("tam-goi-ve-sinh").orElse(null);
                Category thucAn = categoryRepository.findBySlug("thuc-an-dinh-duong").orElse(null);
                Category phuKien = categoryRepository.findBySlug("phu-kien-do-choi").orElse(null);
                Category sucKhoe = categoryRepository.findBySlug("thuoc-suc-khoe").orElse(null);

                Brand bioOrganic = brandRepository.findAll().stream()
                                .filter(b -> b.getSlug().equals("bio-organic")).findFirst().orElse(null);
                Brand royalCanin = brandRepository.findAll().stream()
                                .filter(b -> b.getSlug().equals("royal-canin")).findFirst().orElse(null);
                Brand pawLife = brandRepository.findAll().stream()
                                .filter(b -> b.getSlug().equals("pawlife")).findFirst().orElse(null);
                Brand petLove = brandRepository.findAll().stream()
                                .filter(b -> b.getSlug().equals("petlove")).findFirst().orElse(null);

                // Tắm gội & Vệ sinh
                productRepository.save(Product.builder()
                                .name("Sữa Tắm Bio Organic Cho Thú Cưng")
                                .slug("sua-tam-bio-organic-cho-thu-cung")
                                .sku("SP001")
                                .description(
                                                "Sữa tắm từ thành phần hữu cơ tự nhiên, nhẹ dịu cho da và lông thú cưng. Không chứa paraben, không gây kích ứng. Phù hợp cho chó mèo mọi lứa tuổi.")
                                .shortDescription("Sữa tắm hữu cơ thiên nhiên, nhẹ dịu cho da lông thú cưng")
                                .price(new BigDecimal("95000"))
                                .originalPrice(new BigDecimal("120000"))
                                .stockQuantity(50)
                                .imageUrl("https://images.unsplash.com/photo-1583511655826-05700d52f4d9?w=400&q=80")
                                .category(tamGoi).brand(bioOrganic)
                                .isFeatured(true).averageRating(4.8).totalReviews(124).soldCount(312)
                                .build());

                productRepository.save(Product.builder()
                                .name("Xịt Khử Mùi Vệ Sinh Chuồng")
                                .slug("xit-khu-mui-ve-sinh-chuong")
                                .sku("SP002")
                                .description(
                                                "Xịt khử mùi chuyên dụng cho chuồng trại thú cưng. Tiêu diệt vi khuẩn gây mùi, an toàn khi thú cưng tiếp xúc. Hương thơm tự nhiên dễ chịu kéo dài 8 giờ.")
                                .shortDescription("Khử mùi chuồng hiệu quả, an toàn với thú cưng")
                                .price(new BigDecimal("75000"))
                                .originalPrice(new BigDecimal("95000"))
                                .stockQuantity(80)
                                .imageUrl("https://images.unsplash.com/photo-1585669441742-0a3b2c29f9b1?w=400&q=80")
                                .category(tamGoi).brand(bioOrganic)
                                .isFeatured(true).averageRating(4.6).totalReviews(87).soldCount(245)
                                .build());

                productRepository.save(Product.builder()
                                .name("Dầu Gội Khô Cho Chó Mèo PawLife")
                                .slug("dau-goi-kho-cho-cho-meo-pawlife")
                                .sku("SP003")
                                .description(
                                                "Dầu gội khô tiện lợi, không cần nước. Làm sạch lông, loại bỏ mùi hôi, phù hợp khi thú cưng bị bệnh không tắm được hoặc giữa các lần tắm.")
                                .shortDescription("Gội khô tiện lợi không cần nước, sạch và thơm tức thì")
                                .price(new BigDecimal("85000"))
                                .stockQuantity(40)
                                .imageUrl("https://images.unsplash.com/photo-1601758125946-6ec2ef64daf8?w=400&q=80")
                                .category(tamGoi).brand(pawLife)
                                .isFeatured(false).averageRating(4.5).totalReviews(63).soldCount(178)
                                .build());

                productRepository.save(Product.builder()
                                .name("Nước Hoa Thú Cưng Bio Fresh")
                                .slug("nuoc-hoa-thu-cung-bio-fresh")
                                .sku("SP004")
                                .description(
                                                "Nước hoa dành riêng cho thú cưng, hương thơm nhẹ nhàng, không gây kích ứng da. Thành phần an toàn, không cồn. Giữ hương thơm suốt 6-8 giờ.")
                                .shortDescription("Nước hoa nhẹ nhàng, an toàn dành cho thú cưng")
                                .price(new BigDecimal("120000"))
                                .originalPrice(new BigDecimal("150000"))
                                .stockQuantity(35)
                                .imageUrl("https://images.unsplash.com/photo-1608392405483-a3e2b5ecd33d?w=400&q=80")
                                .category(tamGoi).brand(bioOrganic)
                                .isFeatured(false).averageRating(4.3).totalReviews(45).soldCount(92)
                                .build());

                // Thức ăn & Dinh dưỡng
                productRepository.save(Product.builder()
                                .name("Thức Ăn Hạt Royal Canin Cho Chó Con")
                                .slug("thuc-an-hat-royal-canin-cho-cho-con")
                                .sku("SP005")
                                .description(
                                                "Thức ăn hạt cao cấp Royal Canin dành riêng cho chó con dưới 12 tháng tuổi. Giàu protein, DHA hỗ trợ phát triển não bộ, canxi xây dựng xương chắc khỏe. Túi 1.5kg.")
                                .shortDescription("Thức ăn hạt cao cấp Royal Canin - dinh dưỡng toàn diện cho chó con")
                                .price(new BigDecimal("285000"))
                                .originalPrice(new BigDecimal("320000"))
                                .stockQuantity(60)
                                .imageUrl("https://images.unsplash.com/photo-1589924691995-400dc9ecc119?w=400&q=80")
                                .category(thucAn).brand(royalCanin)
                                .isFeatured(true).averageRating(4.9).totalReviews(203).soldCount(521)
                                .build());

                productRepository.save(Product.builder()
                                .name("Pate Thịt Gà Cho Mèo - Hộp 400g")
                                .slug("pate-thit-ga-cho-meo-hop-400g")
                                .sku("SP006")
                                .description(
                                                "Pate thịt gà tươi ngon, giàu protein và taurine tốt cho tim mèo. Không chất bảo quản, không phẩm màu nhân tạo. Mèo mọi lứa tuổi đều thích.")
                                .shortDescription("Pate thịt gà tươi ngon, không chất bảo quản")
                                .price(new BigDecimal("45000"))
                                .stockQuantity(120)
                                .imageUrl("https://images.unsplash.com/photo-1615247001958-f4bc92fa6a4a?w=400&q=80")
                                .category(thucAn).brand(pawLife)
                                .isFeatured(true).averageRating(4.7).totalReviews(156).soldCount(489)
                                .build());

                productRepository.save(Product.builder()
                                .name("Snack Thưởng Cho Chó Vị Thịt Bò")
                                .slug("snack-thuong-cho-cho-vi-thit-bo")
                                .sku("SP007")
                                .description(
                                                "Bánh snack thưởng vị thịt bò thơm ngon, giúp làm sạch răng và hỗ trợ tiêu hóa. Dạng que dễ cầm, thích hợp cho việc huấn luyện. Gói 200g.")
                                .shortDescription("Snack thưởng vị thịt bò, tốt cho răng miệng")
                                .price(new BigDecimal("55000"))
                                .originalPrice(new BigDecimal("65000"))
                                .stockQuantity(150)
                                .imageUrl("https://images.unsplash.com/photo-1548767797-d8c844163c4a?w=400&q=80")
                                .category(thucAn).brand(petLove)
                                .isFeatured(false).averageRating(4.6).totalReviews(98).soldCount(334)
                                .build());

                productRepository.save(Product.builder()
                                .name("Vitamin Tổng Hợp Cho Mèo PawLife")
                                .slug("vitamin-tong-hop-cho-meo-pawlife")
                                .sku("SP008")
                                .description(
                                                "Viên vitamin tổng hợp bổ sung đầy đủ dưỡng chất thiết yếu cho mèo. Tăng cường miễn dịch, làm đẹp lông, hỗ trợ xương khớp. Hộp 60 viên nhai ngon miệng.")
                                .shortDescription("Vitamin tổng hợp tăng đề kháng, làm đẹp lông mèo")
                                .price(new BigDecimal("165000"))
                                .stockQuantity(45)
                                .imageUrl("https://images.unsplash.com/photo-1559757148-5c350d0d3c56?w=400&q=80")
                                .category(thucAn).brand(pawLife)
                                .isFeatured(false).averageRating(4.5).totalReviews(72).soldCount(198)
                                .build());

                // Phụ kiện & Đồ chơi
                productRepository.save(Product.builder()
                                .name("Vòng Cổ Da Handmade Cho Chó")
                                .slug("vong-co-da-handmade-cho-cho")
                                .sku("SP009")
                                .description(
                                                "Vòng cổ da thật handmade cao cấp, có khóa inox không gỉ. Khắc tên miễn phí theo yêu cầu. Size S/M/L phù hợp nhiều giống chó. Màu nâu, đen, đỏ tía.")
                                .shortDescription("Vòng cổ da thật handmade, khắc tên miễn phí")
                                .price(new BigDecimal("185000"))
                                .originalPrice(new BigDecimal("220000"))
                                .stockQuantity(30)
                                .imageUrl("https://images.unsplash.com/photo-1587300003388-59208cc962cb?w=400&q=80")
                                .category(phuKien).brand(petLove)
                                .isFeatured(true).averageRating(4.8).totalReviews(67).soldCount(143)
                                .build());

                productRepository.save(Product.builder()
                                .name("Đồ Chơi Chuột Bông Cho Mèo - Bộ 5 Cái")
                                .slug("do-choi-chuot-bong-cho-meo-bo-5-cai")
                                .sku("SP010")
                                .description(
                                                "Bộ 5 chuột bông nhồi catnip tự nhiên, kích thích bản năng săn mồi của mèo. An toàn, màu sắc bắt mắt, kích thước vừa phải. Giúp mèo vận động, giảm stress.")
                                .shortDescription("Bộ 5 chuột bông catnip tự nhiên cho mèo vui chơi")
                                .price(new BigDecimal("65000"))
                                .stockQuantity(200)
                                .imageUrl("https://images.unsplash.com/photo-1606214174585-fe31582dc6ee?w=400&q=80")
                                .category(phuKien).brand(petLove)
                                .isFeatured(false).averageRating(4.9).totalReviews(211).soldCount(672)
                                .build());

                productRepository.save(Product.builder()
                                .name("Bát Ăn Inox Kèm Đế Cao Su Chống Trượt")
                                .slug("bat-an-inox-kem-de-cao-su-chong-truot")
                                .sku("SP011")
                                .description(
                                                "Bát ăn inox 304 cao cấp không gỉ, đế cao su chống trượt an toàn. Dung tích 500ml, phù hợp chó mèo cỡ vừa. Dễ vệ sinh, có thể rửa máy rửa chén.")
                                .shortDescription("Bát inox 304 cao cấp, đế chống trượt an toàn")
                                .price(new BigDecimal("45000"))
                                .originalPrice(new BigDecimal("60000"))
                                .stockQuantity(100)
                                .imageUrl("https://images.unsplash.com/photo-1583511655849-b5cbf4a2ce37?w=400&q=80")
                                .category(phuKien).brand(pawLife)
                                .isFeatured(false).averageRating(4.6).totalReviews(88).soldCount(256)
                                .build());

                productRepository.save(Product.builder()
                                .name("Chuồng Vải Oxford Có Đệm Mềm")
                                .slug("chuong-vai-oxford-co-dem-mem")
                                .sku("SP012")
                                .description(
                                                "Chuồng vải Oxford cao cấp chắc chắn, dễ gập gọn mang đi. Có đệm lót mềm mại, mái lưới thoáng khí. Size M 60x42x42cm cho chó mèo 5-10kg.")
                                .shortDescription("Chuồng vải Oxford gấp gọn, đệm mềm thoải mái")
                                .price(new BigDecimal("350000"))
                                .originalPrice(new BigDecimal("420000"))
                                .stockQuantity(25)
                                .imageUrl("https://images.unsplash.com/photo-1548199973-03cce0bbc87b?w=400&q=80")
                                .category(phuKien).brand(petLove)
                                .isFeatured(true).averageRating(4.7).totalReviews(45).soldCount(87)
                                .build());

                productRepository.save(Product.builder()
                                .name("Dây Dắt Chó Tự Thu 5 Mét")
                                .slug("day-dat-cho-tu-thu-5-met")
                                .sku("SP013")
                                .description(
                                                "Dây dắt chó tự thu, dài 5m, chịu lực 25kg. Vỏ nhựa ABS chắc chắn, dây nylon bền bỉ. Nút khóa khẩn cấp và đèn LED phát sáng ban đêm. Phù hợp chó dưới 15kg.")
                                .shortDescription("Dây dắt tự thu 5m, có đèn LED, nút khóa khẩn cấp")
                                .price(new BigDecimal("125000"))
                                .originalPrice(new BigDecimal("160000"))
                                .stockQuantity(55)
                                .imageUrl("https://images.unsplash.com/photo-1601758124510-52d02ddb7cbd?w=400&q=80")
                                .category(phuKien).brand(pawLife)
                                .isFeatured(false).averageRating(4.4).totalReviews(59).soldCount(167)
                                .build());

                // Sức khỏe
                productRepository.save(Product.builder()
                                .name("Thuốc Nhỏ Gáy Trị Ve Rận Chó Mèo")
                                .slug("thuoc-nho-gay-tri-ve-ran-cho-meo")
                                .sku("SP014")
                                .description(
                                                "Thuốc nhỏ gáy trị ve rận, bọ chét hiệu quả trong 1 tháng. Thành phần Fipronil an toàn, không gây hại khi tiếp xúc sau 24h. Hộp 3 ống cho chó 2-10kg.")
                                .shortDescription("Trị ve rận hiệu quả 1 tháng, an toàn cho thú cưng")
                                .price(new BigDecimal("95000"))
                                .stockQuantity(70)
                                .imageUrl("https://images.unsplash.com/photo-1576671081837-49000212a370?w=400&q=80")
                                .category(sucKhoe).brand(pawLife)
                                .isFeatured(false).averageRating(4.7).totalReviews(134).soldCount(398)
                                .build());

                productRepository.save(Product.builder()
                                .name("Kem Dưỡng Lông Bio Coconut")
                                .slug("kem-duong-long-bio-coconut")
                                .sku("SP015")
                                .description(
                                                "Kem dưỡng lông từ dầu dừa tự nhiên, dưỡng ẩm sâu, làm mềm và bóng lông thú cưng. Phù hợp cho chó lông dài như Golden, Poodle, Shih tzu. Không dầu nhờn, dễ hấp thụ.")
                                .shortDescription("Dưỡng lông dầu dừa tự nhiên, mềm mượt bóng đẹp")
                                .price(new BigDecimal("140000"))
                                .originalPrice(new BigDecimal("175000"))
                                .stockQuantity(40)
                                .imageUrl("https://images.unsplash.com/photo-1605002562735-21dc6d5f9fe1?w=400&q=80")
                                .category(tamGoi).brand(bioOrganic)
                                .isFeatured(true).averageRating(4.8).totalReviews(91).soldCount(224)
                                .build());

                System.out.println(">>> Seeded 15 sample products");
        }
        private void seedStaff() {
                if (staffRepository.count() >= 8)
                        return;

                List<ServiceEntity> allServices = serviceRepository.findAll();
                saveStaffIfMissing(Staff.builder().staffCode("NV0001").fullName("Duy Ngu").nickName("Dyn")
                                .avatarUrl("https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=120&q=80")
                                .position("Bác sĩ thú y").level("Lead").specialties("Chăm sóc spa thú cưng")
                                .bio("Chuyên gia chăm sóc thú cưng với nhiều năm kinh nghiệm tại salon.")
                                .averageRating(0.0).totalReviews(0).status(Staff.StaffStatus.ACTIVE)
                                .services(allServices.stream().limit(2).toList()).build());
                saveStaffIfMissing(Staff.builder().staffCode("NV0002").fullName("Nguyễn Minh Anh").nickName("Mina")
                                .avatarUrl("https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=120&q=80")
                                .position("Groomer").level("Senior").specialties("Cắt tỉa lông chó nhỏ")
                                .bio("Phụ trách grooming và tạo kiểu cho các giống chó nhỏ.")
                                .averageRating(4.8).totalReviews(34).status(Staff.StaffStatus.ACTIVE)
                                .services(allServices.stream().skip(1).limit(3).toList()).build());
                saveStaffIfMissing(Staff.builder().staffCode("NV0003").fullName("Trần Quốc Bảo").nickName("Bảo")
                                .avatarUrl("https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?w=120&q=80")
                                .position("Kỹ thuật viên spa").level("Senior").specialties("Spa thư giãn, massage")
                                .bio("Kỹ thuật viên spa nhẹ nhàng, phù hợp thú cưng nhạy cảm.")
                                .averageRating(4.7).totalReviews(28).status(Staff.StaffStatus.ACTIVE)
                                .services(allServices.stream().skip(4).limit(2).toList()).build());
                saveStaffIfMissing(Staff.builder().staffCode("NV0004").fullName("Lê Hoài Nam").nickName("Nam")
                                .avatarUrl("https://images.unsplash.com/photo-1504593811423-6dd665756598?w=120&q=80")
                                .position("Bác sĩ thú y").level("Senior").specialties("Khám tổng quát, tiêm phòng")
                                .bio("Theo dõi sức khỏe, tư vấn dinh dưỡng và tiêm phòng định kỳ.")
                                .averageRating(4.9).totalReviews(41).status(Staff.StaffStatus.ACTIVE)
                                .services(allServices.stream().filter(s -> s.getCategory()!=null && "Chăm sóc sức khỏe".equals(s.getCategory().getName())).limit(3).toList()).build());
                saveStaffIfMissing(Staff.builder().staffCode("NV0005").fullName("Phạm Thu Hà").nickName("Hà")
                                .avatarUrl("https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=120&q=80")
                                .position("Chuyên viên chăm sóc").level("Mid").specialties("Tắm dưỡng, vệ sinh tai")
                                .bio("Phụ trách tắm dưỡng lông và vệ sinh cơ bản cho chó mèo.")
                                .averageRating(4.6).totalReviews(19).status(Staff.StaffStatus.ACTIVE)
                                .services(allServices.stream().filter(s -> s.getCategory()!=null && "Tắm & Vệ sinh".equals(s.getCategory().getName())).limit(3).toList()).build());
                saveStaffIfMissing(Staff.builder().staffCode("NV0006").fullName("Võ Gia Huy").nickName("Huy")
                                .avatarUrl("https://images.unsplash.com/photo-1504257432389-52343af06ae3?w=120&q=80")
                                .position("Groomer").level("Mid").specialties("Cắt tỉa lông mèo, chó lông dài")
                                .bio("Tạo kiểu lông theo yêu cầu, thao tác cẩn thận và thân thiện.")
                                .averageRating(4.5).totalReviews(16).status(Staff.StaffStatus.ACTIVE)
                                .services(allServices.stream().filter(s -> s.getCategory()!=null && "Grooming".equals(s.getCategory().getName())).limit(4).toList()).build());
                saveStaffIfMissing(Staff.builder().staffCode("NV0007").fullName("Đỗ Khánh Linh").nickName("Linh")
                                .avatarUrl("https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=120&q=80")
                                .position("Chuyên viên tư vấn").level("Junior").specialties("Tư vấn dinh dưỡng, lịch chăm sóc")
                                .bio("Hỗ trợ khách hàng chọn lịch hẹn và gói chăm sóc phù hợp.")
                                .averageRating(4.4).totalReviews(12).status(Staff.StaffStatus.ON_LEAVE)
                                .services(allServices.stream().limit(2).toList()).build());
                saveStaffIfMissing(Staff.builder().staffCode("NV0008").fullName("Bùi Đức Long").nickName("Long")
                                .avatarUrl("https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=120&q=80")
                                .position("Nhân viên hỗ trợ").level("Junior").specialties("Đón tiếp, vệ sinh khu vực")
                                .bio("Hỗ trợ vận hành và chuẩn bị phòng dịch vụ hằng ngày.")
                                .averageRating(4.3).totalReviews(8).status(Staff.StaffStatus.INACTIVE)
                                .services(allServices.stream().limit(1).toList()).build());
        }

        private void seedPromotions() {
                if (promotionRepository.count() >= 8)
                        return;

                savePromotionIfMissing(Promotion.builder().code("Giam20").description("Khi mua thú cưng sử dụng khuyến mãi")
                                .discountType(Promotion.DiscountType.PERCENTAGE).discountValue(new BigDecimal("20"))
                                .minOrderAmount(new BigDecimal("100000")).usageLimit(5).usedCount(0)
                                .startDate(LocalDateTime.of(2026, 2, 3, 0, 0)).endDate(LocalDateTime.of(2027, 2, 3, 23, 59))
                                .isActive(true).build());
                savePromotionIfMissing(Promotion.builder().code("SPA10").description("Giảm 10% cho dịch vụ spa thư giãn")
                                .discountType(Promotion.DiscountType.PERCENTAGE).discountValue(new BigDecimal("10"))
                                .minOrderAmount(new BigDecimal("150000")).usageLimit(30).usedCount(4)
                                .startDate(LocalDateTime.now().minusDays(10)).endDate(LocalDateTime.now().plusMonths(2)).isActive(true).build());
                savePromotionIfMissing(Promotion.builder().code("NEWPET50").description("Khách hàng mới giảm trực tiếp 50.000đ")
                                .discountType(Promotion.DiscountType.FIXED).discountValue(new BigDecimal("50000"))
                                .minOrderAmount(new BigDecimal("300000")).maxDiscount(new BigDecimal("50000")).usageLimit(50).usedCount(12)
                                .startDate(LocalDateTime.now().minusDays(15)).endDate(LocalDateTime.now().plusMonths(3)).isActive(true).build());
                savePromotionIfMissing(Promotion.builder().code("CATDAY15").description("Ưu đãi 15% cho dịch vụ mèo vào thứ 3")
                                .discountType(Promotion.DiscountType.PERCENTAGE).discountValue(new BigDecimal("15"))
                                .minOrderAmount(new BigDecimal("120000")).usageLimit(20).usedCount(6)
                                .startDate(LocalDateTime.now().minusDays(5)).endDate(LocalDateTime.now().plusMonths(1)).isActive(true).build());
                savePromotionIfMissing(Promotion.builder().code("DOGSPA99").description("Combo spa chó chỉ từ 99.000đ")
                                .discountType(Promotion.DiscountType.FIXED).discountValue(new BigDecimal("99000"))
                                .minOrderAmount(new BigDecimal("400000")).maxDiscount(new BigDecimal("99000")).usageLimit(15).usedCount(7)
                                .startDate(LocalDateTime.now().minusMonths(1)).endDate(LocalDateTime.now().plusDays(20)).isActive(true).build());
                savePromotionIfMissing(Promotion.builder().code("SUMMER25").description("Khuyến mãi mùa hè giảm 25% phụ kiện")
                                .discountType(Promotion.DiscountType.PERCENTAGE).discountValue(new BigDecimal("25"))
                                .minOrderAmount(new BigDecimal("250000")).usageLimit(100).usedCount(40)
                                .startDate(LocalDateTime.now().minusDays(20)).endDate(LocalDateTime.now().plusMonths(4)).isActive(true).build());
                savePromotionIfMissing(Promotion.builder().code("FREESHIP30").description("Giảm 30.000đ phí vận chuyển cho đơn online")
                                .discountType(Promotion.DiscountType.FIXED).discountValue(new BigDecimal("30000"))
                                .minOrderAmount(new BigDecimal("199000")).maxDiscount(new BigDecimal("30000")).usageLimit(80).usedCount(23)
                                .startDate(LocalDateTime.now().minusDays(7)).endDate(LocalDateTime.now().plusMonths(1)).isActive(true).build());
                savePromotionIfMissing(Promotion.builder().code("VIPCARE12").description("Ưu đãi 12% cho khách hàng thân thiết")
                                .discountType(Promotion.DiscountType.PERCENTAGE).discountValue(new BigDecimal("12"))
                                .minOrderAmount(new BigDecimal("500000")).usageLimit(200).usedCount(56)
                                .startDate(LocalDateTime.now().minusMonths(2)).endDate(LocalDateTime.now().plusMonths(6)).isActive(true).build());
        }

        private void seedContacts() {
                if (contactRepository.count() >= 8)
                        return;

                saveContactIfMissing(Contact.builder().fullName("Hải Vũ").email("vungochai02102003@gmail.com")
                                .phone("0388867089").subject("Mua bán thú cưng")
                                .message("Mình muốn được tư vấn về thú cưng phù hợp cho người mới nuôi.")
                                .status(Contact.ContactStatus.READ).adminNote("Đã xem và chờ phản hồi thêm.").build());
                saveContactIfMissing(Contact.builder().fullName("Nguyễn Thu Trang").email("trang.pet@gmail.com")
                                .phone("0901234567").subject("Đặt lịch grooming cho mèo")
                                .message("Mèo Anh lông dài của mình cần cắt tỉa cuối tuần này, salon còn lịch không?")
                                .status(Contact.ContactStatus.NEW).build());
                saveContactIfMissing(Contact.builder().fullName("Lê Hữu Tài").email("taile@gmail.com")
                                .phone("0912345678").subject("Tư vấn thức ăn cho chó Poodle")
                                .message("Mình cần tư vấn loại hạt mềm bụng cho chó Poodle 8 tháng tuổi.")
                                .status(Contact.ContactStatus.REPLIED).adminNote("Đã gửi gợi ý qua email.").build());
                saveContactIfMissing(Contact.builder().fullName("Phạm Bảo Ngọc").email("baongoc@gmail.com")
                                .phone("0934567890").subject("Phản ánh đơn hàng giao chậm")
                                .message("Đơn hàng của mình giao chậm 2 ngày, nhờ shop kiểm tra giúp.")
                                .status(Contact.ContactStatus.CLOSED).adminNote("Đã hỗ trợ hoàn phí ship.").build());
                saveContactIfMissing(Contact.builder().fullName("Trần Gia Hân").email("giahannn@gmail.com")
                                .phone("0977123456").subject("Hỏi về khách sạn thú cưng")
                                .message("Salon có giữ chó qua đêm 2 ngày dịp lễ không?")
                                .status(Contact.ContactStatus.NEW).build());
                saveContactIfMissing(Contact.builder().fullName("Võ Minh Khoa").email("minhkhoa@gmail.com")
                                .phone("0988123456").subject("Đổi lịch hẹn")
                                .message("Mình muốn đổi lịch hẹn từ chiều sang buổi sáng ngày mai.")
                                .status(Contact.ContactStatus.READ).build());
                saveContactIfMissing(Contact.builder().fullName("Đặng Thảo Vy").email("thaovy@gmail.com")
                                .phone("0966123456").subject("Hỏi về combo spa")
                                .message("Combo spa cho chó 7kg gồm những gì và giá bao nhiêu?")
                                .status(Contact.ContactStatus.REPLIED).adminNote("Đã gửi bảng giá combo spa.").build());
                saveContactIfMissing(Contact.builder().fullName("Ngô Quốc Khánh").email("quockhanh@gmail.com")
                                .phone("0944123456").subject("Bảo hành sản phẩm")
                                .message("Vòng cổ thông minh mới mua bị lỗi sạc, shop hỗ trợ giúp mình.")
                                .status(Contact.ContactStatus.CLOSED).adminNote("Đã đổi sản phẩm mới cho khách.").build());
        }

        private void seedReviews() {
                if (reviewRepository.count() >= 8)
                        return;

                User reviewer = userRepository.findByEmail("admin@ume.vn").orElseGet(() -> userRepository.findAll().stream().findFirst().orElse(null));
                if (reviewer == null)
                        return;
                List<Product> products = productRepository.findAll();
                List<ServiceEntity> services = serviceRepository.findAll();
                if (products.isEmpty() && services.isEmpty())
                        return;

                saveReviewIfMissing(Review.builder().user(reviewer).product(products.size() > 0 ? products.get(0) : null)
                                .rating(5).comment("Sản phẩm rất ổn, đóng gói kỹ và giao hàng nhanh.")
                                .adminReply("Cảm ơn bạn đã tin tưởng UME!").isApproved(true).build());
                saveReviewIfMissing(Review.builder().user(reviewer).service(services.size() > 0 ? services.get(0) : null)
                                .rating(5).comment("Dịch vụ nhẹ nhàng, thú cưng của mình hợp tác hơn hẳn.")
                                .adminReply("Rất vui vì bé có trải nghiệm tốt.").isApproved(true).build());
                saveReviewIfMissing(Review.builder().user(reviewer).product(products.size() > 1 ? products.get(1) : null)
                                .rating(4).comment("Chất lượng tốt, giá hợp lý, sẽ mua lại lần sau.")
                                .isApproved(true).build());
                saveReviewIfMissing(Review.builder().user(reviewer).service(services.size() > 1 ? services.get(1) : null)
                                .rating(4).comment("Nhân viên thân thiện, tư vấn kỹ trước khi làm dịch vụ.")
                                .isApproved(true).build());
                saveReviewIfMissing(Review.builder().user(reviewer).product(products.size() > 2 ? products.get(2) : null)
                                .rating(5).comment("Bé nhà mình dùng xong không bị kích ứng, rất yên tâm.")
                                .adminReply("Cảm ơn phản hồi tích cực từ bạn nhé!").isApproved(true).build());
                saveReviewIfMissing(Review.builder().user(reviewer).service(services.size() > 2 ? services.get(2) : null)
                                .rating(3).comment("Dịch vụ ổn nhưng mình mong thời gian xử lý nhanh hơn một chút.")
                                .isApproved(false).build());
                saveReviewIfMissing(Review.builder().user(reviewer).product(products.size() > 3 ? products.get(3) : null)
                                .rating(5).comment("Thiết kế đẹp, đúng mô tả, thú cưng rất thích.")
                                .isApproved(true).build());
                saveReviewIfMissing(Review.builder().user(reviewer).service(services.size() > 3 ? services.get(3) : null)
                                .rating(4).comment("Không gian sạch sẽ, đặt lịch dễ, mình sẽ quay lại.")
                                .adminReply("UME luôn sẵn sàng phục vụ bạn lần sau.").isApproved(true).build());
        }

        private void saveCategoryIfMissing(Category category) {
                if (category.getSlug() != null && categoryRepository.findBySlug(category.getSlug()).isPresent())
                        return;
                categoryRepository.save(category);
        }

        private void saveBrandIfMissing(Brand brand) {
                boolean exists = brandRepository.findAll().stream().anyMatch(b -> b.getSlug() != null && b.getSlug().equals(brand.getSlug()));
                if (!exists) brandRepository.save(brand);
        }

        private void saveServiceCategoryIfMissing(ServiceCategory category) {
                boolean exists = serviceCategoryRepository.findAll().stream().anyMatch(c -> c.getName().equalsIgnoreCase(category.getName()));
                if (!exists) serviceCategoryRepository.save(category);
        }

        private void saveServiceIfMissing(ServiceEntity service) {
                boolean exists = serviceRepository.findAll().stream().anyMatch(s -> s.getName().equalsIgnoreCase(service.getName()));
                if (!exists) serviceRepository.save(service);
        }

        private void saveStaffIfMissing(Staff staff) {
                boolean exists = staffRepository.findAll().stream().anyMatch(s -> s.getStaffCode() != null && s.getStaffCode().equalsIgnoreCase(staff.getStaffCode()));
                if (!exists) staffRepository.save(staff);
        }

        private void savePromotionIfMissing(Promotion promotion) {
                if (promotionRepository.findByCode(promotion.getCode()).isPresent())
                        return;
                promotionRepository.save(promotion);
        }

        private void saveContactIfMissing(Contact contact) {
                boolean exists = contactRepository.findAll().stream().anyMatch(c -> c.getEmail() != null && c.getEmail().equalsIgnoreCase(contact.getEmail())
                                && c.getSubject() != null && c.getSubject().equalsIgnoreCase(contact.getSubject()));
                if (!exists) contactRepository.save(contact);
        }

        private void saveReviewIfMissing(Review review) {
                if (review.getProduct() == null && review.getService() == null)
                        return;
                boolean exists = reviewRepository.findAll().stream().anyMatch(r -> r.getUser() != null && review.getUser() != null && r.getUser().getId().equals(review.getUser().getId())
                                && ((r.getProduct() != null && review.getProduct() != null && r.getProduct().getId().equals(review.getProduct().getId()))
                                    || (r.getService() != null && review.getService() != null && r.getService().getId().equals(review.getService().getId())))
                                && r.getComment() != null && r.getComment().equalsIgnoreCase(review.getComment()));
                if (!exists) reviewRepository.save(review);
        }

}
