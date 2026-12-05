package ua.smachnobox.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import ua.smachnobox.model.Box;
import ua.smachnobox.model.Ingredient;
import ua.smachnobox.model.NutritionalValue;
import ua.smachnobox.model.User;
import ua.smachnobox.model.enums.Role;
import ua.smachnobox.repository.BoxRepository;
import ua.smachnobox.repository.IngredientRepository;
import ua.smachnobox.repository.UserRepository;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedDatabase(
            UserRepository userRepository,
            IngredientRepository ingredientRepository,
            BoxRepository boxRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (userRepository.count() == 0) {
                User admin = new User();
                admin.setFullName("Адміністратор SmachnoBox");
                admin.setEmail("admin@smachnobox.ua");
                admin.setPhone("+380990000001");
                admin.setPasswordHash(passwordEncoder.encode("Admin123"));
                admin.setRole(Role.admin);
                userRepository.save(admin);
            }

            if (boxRepository.count() == 0) {
                Ingredient chicken = createIng("Куряче філе гриль (добова норма)", "М'ясо", 130, 350, 560, 110.0, 12.0, 0.0);
                Ingredient turkey = createIng("Філе індички су-від (добова норма)", "М'ясо", 180, 350, 490, 105.0, 7.0, 0.0);
                Ingredient beef = createIng("Томлена телятина (добова норма)", "М'ясо", 250, 300, 630, 75.0, 33.0, 0.0);
                Ingredient salmon = createIng("Філе лосося на пару (добова норма)", "Риба", 320, 250, 520, 50.0, 35.0, 0.0);
                Ingredient shrimp = createIng("Тигрові креветки (добова норма)", "Морепродукти", 380, 250, 250, 60.0, 2.0, 1.0);
                Ingredient tofu = createIng("Органічний тофу (добова норма)", "Веган", 140, 350, 520, 55.0, 30.0, 10.0);
                Ingredient buckwheat = createIng("Гречана крупа (добова порція гарніру)", "Гарніри", 45, 400, 440, 16.0, 3.0, 85.0);
                Ingredient bulgur = createIng("Булгур з овочами (добова порція гарніру)", "Гарніри", 70, 400, 480, 14.0, 5.0, 95.0);
                Ingredient pumpkin = createIng("Пюре із запеченого гарбуза", "Гарніри", 60, 350, 245, 5.0, 1.0, 55.0);
                Ingredient greenBeans = createIng("Стручкова квасоля та броколі", "Овочі", 90, 300, 120, 8.0, 1.0, 20.0);
                Ingredient beetroot = createIng("Буряк з волоським горіхом та олією", "Овочі", 85, 250, 380, 8.0, 25.0, 30.0);
                Ingredient avocado = createIng("Свіже авокадо (на кілька прийомів)", "Овочі", 120, 150, 240, 3.0, 22.0, 12.0);
                Ingredient complexSalad = createIng("Мікс салатів з оливковою олією та насінням", "Овочі", 110, 300, 350, 6.0, 32.0, 10.0);

                ingredientRepository.saveAll(List.of(
                        chicken, turkey, beef, salmon, shrimp, tofu,
                        buckwheat, bulgur, pumpkin, greenBeans, beetroot, avocado, complexSalad
                ));

                Box freshStart = createBox(
                        "Набір \"Свіжий старт\"",
                        "Оптимізований базовий раціон із розрахованим балансом макронутрієнтів. Забезпечує стабільний рівень глюкози завдяки складним вуглеводам.",
                        "550.00",
                        "https://res.cloudinary.com/coursework-smachnobox/image/upload/q_auto/f_auto/v1780925575/start_q4rnwa.jpg",
                        List.of("Збалансований"),
                        List.of(chicken, buckwheat, greenBeans, complexSalad)
                );

                Box vegetarian = createBox(
                        "Набір \"Вегетаріанський\"",
                        "Рослинний протокол харчування з повноцінним амінокислотним профілем. Джерело рослинного протеїну та клітковини для підтримки мікробіому.",
                        "605.00",
                        "https://res.cloudinary.com/coursework-smachnobox/image/upload/q_auto/f_auto/v1780925655/vegeterian_ixnmcv.jpg",
                        List.of("Вегетаріанський", "Без м`яса"),
                        List.of(tofu, bulgur, beetroot, complexSalad)
                );

                Box balance = createBox(
                        "Набір \"Баланс\"",
                        "Універсальний дієтичний комплекс із точним співвідношенням білків, жирів та вуглеводів. Спрямований на підтримку метаболічного гомеостазу.",
                        "570.00",
                        "https://res.cloudinary.com/coursework-smachnobox/image/upload/q_auto/f_auto/v1780924627/balance_vrgyx6.jpg",
                        List.of("Дієтичний", "Збалансований"),
                        List.of(turkey, bulgur, pumpkin, complexSalad)
                );

                Box omega = createBox(
                        "Набір \"Омега-3 заряд\"",
                        "Спеціалізований набір із високою концентрацією поліненасичених жирних кислот. Підтримує когнітивні функції та серцево-судинну систему.",
                        "995.00",
                        "https://res.cloudinary.com/coursework-smachnobox/image/upload/q_auto/f_auto/v1780927567/omega_3_rjrbrg.jpg",
                        List.of("Омега жири", "Кето"),
                        List.of(salmon, avocado, beetroot, greenBeans)
                );

                Box meat = createBox(
                        "Набір \"М'ясний\"",
                        "Високобілковий раціон, розроблений для стимуляції м'язової гіпертрофії та відновлення після інтенсивних фізичних навантажень.",
                        "750.00",
                        "https://res.cloudinary.com/coursework-smachnobox/image/upload/q_auto/f_auto/v1780927801/meat3_bok0ux.jpg",
                        List.of("Для спортсменів", "Високий білок"),
                        List.of(beef, chicken, buckwheat, greenBeans)
                );

                Box seafood = createBox(
                        "Набір \"Морський\"",
                        "Пескетаріанський комплекс, збагачений йодом, цинком та легкозасвоюваним протеїном високої біологічної цінності.",
                        "1050.00",
                        "https://res.cloudinary.com/coursework-smachnobox/image/upload/q_auto/f_auto/v1780928094/seafood_sfpebf.png",
                        List.of("Амінокислоти", "Морепродукти"),
                        List.of(shrimp, salmon, pumpkin, complexSalad)
                );

                boxRepository.saveAll(List.of(freshStart, vegetarian, balance, omega, meat, seafood));
            }
        };
    }

    private Ingredient createIng(String name, String category, int price, int weight, int kcal, double p, double f, double c) {
        Ingredient i = new Ingredient();
        i.setName(name);
        i.setCategory(category);
        i.setPrice(BigDecimal.valueOf(price));
        i.setWeightGrams(weight);
        i.setNutritionalValue(new NutritionalValue(kcal, p, f, c));
        i.setAvailable(true);
        return i;
    }

    private Box createBox(String title, String description, String price, String imageUrl, List<String> tags, List<Ingredient> ingredients) {
        Box b = new Box();
        b.setTitle(title);
        b.setDescription(description);
        b.setPrice(new BigDecimal(price));
        b.setImageUrl(imageUrl);
        b.setTags(tags);
        b.setIngredients(ingredients);
        return b;
    }
}