package com.foodprep.app.data.database

import com.foodprep.app.data.model.EmergencyFoodEntry
import com.foodprep.app.data.model.FoodCategory

/**
 * Offline emergency food reference database.
 * Shelf-life notes reflect general USDA / Ready.gov storage guidance rather than invented expiry dates.
 */
object EmergencyFoodDatabase {

    val entries: List<EmergencyFoodEntry> = listOf(
        // 1. GRAINS & PASTA (4)
        EmergencyFoodEntry(
            id = "gr-1",
            name = "Long-Grain White Rice",
            category = FoodCategory.GRAINS,
            description = "High-calorie staple grain that is easy to digest and pairs well with beans or canned meats.",
            storageInstructions = "Keep dry in airtight food-grade containers or mylar bags away from heat, moisture, and pests.",
            shelfLifeCondition = "Very long shelf life when kept cool, dry, and sealed against oxygen and moisture.",
            preparationSteps = "Rinse rice if water allows. Combine 1 part rice with 2 parts water, bring to a boil, cover, and simmer until tender.",
            requiredEquipment = "Pot with lid, heat source, clean water"
        ),
        EmergencyFoodEntry(
            id = "gr-2",
            name = "Rolled Oats",
            category = FoodCategory.GRAINS,
            description = "Nutritious whole-grain cereal suitable for hot porridge or no-cook soaking.",
            storageInstructions = "Store in tightly sealed containers in a cool, dark, and dry pantry.",
            shelfLifeCondition = "Maintains best quality when kept dry and cool; check for off-odors or moisture before use.",
            preparationSteps = "For hot oats, simmer 1 part oats with 2 parts water for 5 minutes. For no-cook, soak in clean water or milk for several hours.",
            requiredEquipment = "Bowl or pot, spoon, clean water (heat optional)"
        ),
        EmergencyFoodEntry(
            id = "gr-3",
            name = "Dry Pasta",
            category = FoodCategory.GRAINS,
            description = "Shelf-stable wheat carbohydrate ideal for filling emergency meals.",
            storageInstructions = "Keep unopened in original packaging inside a dry, airtight bin away from humidity.",
            shelfLifeCondition = "Stays safe long-term when kept completely dry and pest-free; always inspect packaging for damage.",
            preparationSteps = "Boil in clean water until tender, drain carefully, and serve with canned sauce or oil.",
            requiredEquipment = "Pot, heat source, colander or slotted spoon"
        ),
        EmergencyFoodEntry(
            id = "gr-4",
            name = "Saltine Crackers",
            category = FoodCategory.GRAINS,
            description = "Ready-to-eat crisp carbohydrate ideal for pairing with peanut butter, tuna, or soup.",
            storageInstructions = "Keep sleeves tightly sealed inside a crush-proof, airtight container.",
            shelfLifeCondition = "Best quality when protected from humidity and heat; discard if stale, damp, or damaged.",
            preparationSteps = "Ready to eat straight from the package with no cooking required.",
            requiredEquipment = "None required"
        ),

        // 2. CANNED GOODS (4)
        EmergencyFoodEntry(
            id = "cg-1",
            name = "Canned Vegetable Soup",
            category = FoodCategory.CANNED_GOODS,
            description = "Balanced ready-to-eat meal containing vegetables, broth, and mild seasoning.",
            storageInstructions = "Store upright in a cool, dry place away from freezing temperatures. Do not use dented, swollen, or rusted cans.",
            shelfLifeCondition = "Safe indefinitely if can seal remains completely intact and undamaged; quality is best when rotated periodically.",
            preparationSteps = "Open can and eat directly if needed, or heat gently in a pot until steaming.",
            requiredEquipment = "Manual can opener, spoon (pot and stove optional)"
        ),
        EmergencyFoodEntry(
            id = "cg-2",
            name = "Canned Diced Tomatoes",
            category = FoodCategory.CANNED_GOODS,
            description = "Versatile cooking base that adds moisture, flavor, and vitamin C to grains and beans.",
            storageInstructions = "Keep in a cool, dry cabinet away from direct sunlight. Discard any bulging, leaking, or deeply dented cans.",
            shelfLifeCondition = "High-acid canned foods remain safe while the seal is intact; rotate for best flavor and color.",
            preparationSteps = "Open and drain or add directly to rice, pasta, or stews.",
            requiredEquipment = "Manual can opener"
        ),
        EmergencyFoodEntry(
            id = "cg-3",
            name = "Canned Peaches in Juice",
            category = FoodCategory.CANNED_GOODS,
            description = "Ready-to-eat fruit providing quick energy, hydration, and vitamin C.",
            storageInstructions = "Store at stable room temperature in a dry pantry. Inspect seams and lids before opening.",
            shelfLifeCondition = "Safe as long as the can is intact and free of rust, leaks, or swelling; refrigerate leftovers promptly.",
            preparationSteps = "Open can and serve directly; juice can be consumed for hydration.",
            requiredEquipment = "Manual can opener, spoon"
        ),
        EmergencyFoodEntry(
            id = "cg-4",
            name = "Canned Sweet Corn",
            category = FoodCategory.CANNED_GOODS,
            description = "Mild, kid-friendly canned vegetable providing dietary fiber and carbohydrates.",
            storageInstructions = "Store in a cool, dry location away from extreme heat. Avoid cans with compromised seals.",
            shelfLifeCondition = "Safe while hermetically sealed and undamaged; check manufacturer printed date on the can for quality.",
            preparationSteps = "Drain liquid if desired and eat cold or warmed.",
            requiredEquipment = "Manual can opener, fork or spoon"
        ),

        // 3. WATER & HYDRATION (4)
        EmergencyFoodEntry(
            id = "wt-1",
            name = "Commercially Bottled Water",
            category = FoodCategory.WATER,
            description = "Primary sealed drinking water source for emergencies (Ready.gov recommends 1 gallon per person per day).",
            storageInstructions = "Store in original sealed containers in a cool, dark place away from chemicals and direct sunlight.",
            shelfLifeCondition = "Safe long-term when unopened and stored properly; replace if seal is broken or container is compromised.",
            preparationSteps = "Open cap and drink directly. Do not drink if water appears cloudy or smells unusual.",
            requiredEquipment = "None required"
        ),
        EmergencyFoodEntry(
            id = "wt-2",
            name = "Water Purification Tablets",
            category = FoodCategory.WATER,
            description = "Compact chemical treatment tablets used to disinfect questionable freshwater sources.",
            storageInstructions = "Keep tightly sealed in original moisture-proof packaging out of reach of children.",
            shelfLifeCondition = "Follow the manufacturer label for potency; discard tablets that are discolored or crumbled.",
            preparationSteps = "Filter out visible debris, add tablet per package instructions, wait the required contact time before drinking.",
            requiredEquipment = "Clean water bottle, cloth/filter for sediment"
        ),
        EmergencyFoodEntry(
            id = "wt-3",
            name = "Portable Water Filter Straw",
            category = FoodCategory.WATER,
            description = "Mechanical hollow-fiber filter that removes bacteria and protozoa from natural water sources.",
            storageInstructions = "Backflush with clean water after use, air-dry thoroughly, and store away from freezing temperatures.",
            shelfLifeCondition = "Ready for long-term storage when dry and undamaged; do not use if filter casing is cracked or frozen while wet.",
            preparationSteps = "Submerge intake end in freshwater and drink slowly through the mouthpiece as directed by the manufacturer.",
            requiredEquipment = "None required"
        ),
        EmergencyFoodEntry(
            id = "wt-4",
            name = "Electrolyte Drink Powder",
            category = FoodCategory.WATER,
            description = "Single-serve packets that replenish sodium and potassium during heat or dehydration.",
            storageInstructions = "Keep packets dry and sealed in a cool pouch or container.",
            shelfLifeCondition = "Maintains quality when protected from moisture and heat; discard clumped or open packets.",
            preparationSteps = "Dissolve one packet completely in the recommended volume of safe drinking water.",
            requiredEquipment = "Clean cup or water bottle, spoon"
        ),

        // 4. PROTEIN & MEAT (4)
        EmergencyFoodEntry(
            id = "pr-1",
            name = "Canned Tuna in Oil",
            category = FoodCategory.PROTEIN,
            description = "Lean, ready-to-eat protein rich in omega-3 fatty acids; oil adds extra emergency calories.",
            storageInstructions = "Store in a cool, dry place. Discard cans that are bulging, leaking, or heavily dented along seams.",
            shelfLifeCondition = "Safe while the commercial seal remains intact; refrigerate any unused portion promptly after opening.",
            preparationSteps = "Open can and eat directly, with crackers, or mixed into cooked rice or pasta.",
            requiredEquipment = "Manual can opener (unless pull-tab), fork"
        ),
        EmergencyFoodEntry(
            id = "pr-2",
            name = "Canned Chicken Breast",
            category = FoodCategory.PROTEIN,
            description = "Pre-cooked, tender poultry suitable for quick salads, soups, and rice bowls.",
            storageInstructions = "Store upright in a dry, temperate pantry. Always inspect for rust, swelling, or broken seals.",
            shelfLifeCondition = "Safe indefinitely when can integrity is preserved; rotate periodically for optimal texture.",
            preparationSteps = "Drain broth if desired and serve cold or warmed in soup or grains.",
            requiredEquipment = "Manual can opener, fork"
        ),
        EmergencyFoodEntry(
            id = "pr-3",
            name = "Peanut Butter",
            category = FoodCategory.PROTEIN,
            description = "Calorie-dense, no-cook spread packed with protein and healthy fats.",
            storageInstructions = "Keep tightly sealed in a cool, dark place away from heat to slow oil separation.",
            shelfLifeCondition = "Best quality when unopened and cool; discard if it develops a rancid odor, mold, or broken seal.",
            preparationSteps = "Stir separated oil if needed and spread on crackers or eat by the spoonful.",
            requiredEquipment = "Spoon or butter knife"
        ),
        EmergencyFoodEntry(
            id = "pr-4",
            name = "Canned Sardines",
            category = FoodCategory.PROTEIN,
            description = "Nutrient-dense small fish supplying protein, calcium, and vitamin D with no cooking required.",
            storageInstructions = "Keep sealed cans in a cool, dry pantry. Do not consume from swollen or damaged tins.",
            shelfLifeCondition = "Long-lasting while sealed; refrigerate and consume leftovers quickly after opening.",
            preparationSteps = "Open pull-tab or use can opener and eat directly or on crackers.",
            requiredEquipment = "Manual can opener (if no pull-tab), fork"
        ),

        // 5. BEANS & LEGUMES (4)
        EmergencyFoodEntry(
            id = "bl-1",
            name = "Canned Black Beans",
            category = FoodCategory.BEANS_LEGUMES,
            description = "Ready-to-eat plant protein high in fiber and complex carbohydrates.",
            storageInstructions = "Store in a cool, dry pantry. Discard any can that is leaking, rusted, or swollen.",
            shelfLifeCondition = "Safe while hermetically sealed and undamaged; check printed date on the can for peak quality.",
            preparationSteps = "Drain and rinse if water allows, then eat cold or heat with rice and spices.",
            requiredEquipment = "Manual can opener, spoon"
        ),
        EmergencyFoodEntry(
            id = "bl-2",
            name = "Dried Red Lentils",
            category = FoodCategory.BEANS_LEGUMES,
            description = "Fast-cooking legume rich in protein and iron that requires no overnight soaking.",
            storageInstructions = "Store in airtight food-grade containers in a cool, dry, pest-free environment.",
            shelfLifeCondition = "Very long shelf life when kept dry; older lentils may simply take longer to soften when cooked.",
            preparationSteps = "Rinse well, combine 1 part lentils with 3 parts water, and simmer until soft (about 15–20 minutes).",
            requiredEquipment = "Pot with lid, heat source, clean water"
        ),
        EmergencyFoodEntry(
            id = "bl-3",
            name = "Canned Chickpeas",
            category = FoodCategory.BEANS_LEGUMES,
            description = "Mild, versatile beans ideal for no-cook salads or hearty stews.",
            storageInstructions = "Keep in a cool, dry cabinet away from temperature extremes.",
            shelfLifeCondition = "Safe when can seal is intact; rotate stock periodically for best texture.",
            preparationSteps = "Open can, drain liquid (or reserve for cooking), and eat directly or mash with oil and salt.",
            requiredEquipment = "Manual can opener, spoon or fork"
        ),
        EmergencyFoodEntry(
            id = "bl-4",
            name = "Dried Pinto Beans",
            category = FoodCategory.BEANS_LEGUMES,
            description = "Affordable bulk staple offering steady energy and plant-based protein.",
            storageInstructions = "Seal tightly against moisture, insects, and light in a cool storage area.",
            shelfLifeCondition = "Stores safely for extended periods when completely dry; inspect for moisture or pests before cooking.",
            preparationSteps = "Sort and rinse, soak overnight in clean water, then boil in fresh water until tender.",
            requiredEquipment = "Large pot, heat source, ample clean water"
        ),

        // 6. DAIRY & ALTERNATIVES (4)
        EmergencyFoodEntry(
            id = "da-1",
            name = "Powdered Whole Milk",
            category = FoodCategory.DAIRY_ALT,
            description = "Shelf-stable dairy powder for drinking, coffee, oatmeal, and baking.",
            storageInstructions = "Keep tightly sealed in a cool, dry place; avoid leaving open pouches exposed to humidity.",
            shelfLifeCondition = "Best quality when sealed and kept cool; check for off-smells, clumping, or moisture before use.",
            preparationSteps = "Whisk powder into clean drinking water according to the package ratio until dissolved.",
            requiredEquipment = "Clean cup or pitcher, spoon"
        ),
        EmergencyFoodEntry(
            id = "da-2",
            name = "Shelf-Stable UHT Milk",
            category = FoodCategory.DAIRY_ALT,
            description = "Ultra-high temperature pasteurized milk packaged in aseptic cartons.",
            storageInstructions = "Store unopened cartons in a cool, dry pantry. Refrigerate immediately after opening.",
            shelfLifeCondition = "Safe unopened until seal is compromised; follow carton label once opened.",
            preparationSteps = "Shake gently, open carton, and pour directly.",
            requiredEquipment = "Cup (optional)"
        ),
        EmergencyFoodEntry(
            id = "da-3",
            name = "Evaporated Milk",
            category = FoodCategory.DAIRY_ALT,
            description = "Concentrated canned milk that adds richness and calories to soups, oats, and drinks.",
            storageInstructions = "Store cans in a cool, dry pantry away from freezing or high heat.",
            shelfLifeCondition = "Safe while can remains sealed and undamaged; refrigerate leftovers promptly after opening.",
            preparationSteps = "Open can and use undiluted or mix with equal parts clean water.",
            requiredEquipment = "Manual can opener"
        ),
        EmergencyFoodEntry(
            id = "da-4",
            name = "Shelf-Stable Oat Milk",
            category = FoodCategory.DAIRY_ALT,
            description = "Lactose-free plant milk alternative in aseptic packaging.",
            storageInstructions = "Keep unopened at room temperature away from direct sunlight. Refrigerate after opening.",
            shelfLifeCondition = "Safe unopened while carton seal is intact; discard if swollen, leaking, or sour.",
            preparationSteps = "Shake well before pouring onto cereal, oats, or into drinks.",
            requiredEquipment = "Cup (optional)"
        ),

        // 7. ENERGY & RATIONS (4)
        EmergencyFoodEntry(
            id = "en-1",
            name = "High-Calorie Ration Bars",
            category = FoodCategory.SNACKS,
            description = "Compact, non-thirst-provoking emergency food bars designed for go-bags.",
            storageInstructions = "Keep in original vacuum-sealed foil wrapper inside a cool, dry emergency kit.",
            shelfLifeCondition = "Designed for extended storage while wrapper remains sealed; follow manufacturer storage instructions.",
            preparationSteps = "Open wrapper and consume directly in small portions as needed.",
            requiredEquipment = "None required"
        ),
        EmergencyFoodEntry(
            id = "en-2",
            name = "Mixed Nuts & Trail Mix",
            category = FoodCategory.SNACKS,
            description = "Calorie-dense blend of nuts, seeds, and dried fruit for quick energy boosts.",
            storageInstructions = "Store airtight in a cool, dark place to prevent oils from going rancid.",
            shelfLifeCondition = "Best quality when cool and sealed; discard if nuts smell bitter or rancid.",
            preparationSteps = "Ready to eat straight from the pouch.",
            requiredEquipment = "None required"
        ),
        EmergencyFoodEntry(
            id = "en-3",
            name = "Raw Honey",
            category = FoodCategory.SNACKS,
            description = "Natural sweetener that supplies fast carbohydrates and improves plain oats or tea.",
            storageInstructions = "Keep tightly capped at room temperature in a dry pantry.",
            shelfLifeCondition = "Naturally resists spoilage indefinitely when kept sealed and free of added water.",
            preparationSteps = "Use directly as a spread or stir into warm drinks; gently warm container if crystallized.",
            requiredEquipment = "Spoon"
        ),
        EmergencyFoodEntry(
            id = "en-4",
            name = "Dried Raisins & Dates",
            category = FoodCategory.SNACKS,
            description = "Compact dried fruit providing natural sugars, potassium, and fiber.",
            storageInstructions = "Store in tightly sealed pouches or jars away from heat and moisture.",
            shelfLifeCondition = "Maintains quality when dry and cool; discard if moldy or unusually fermented.",
            preparationSteps = "Eat directly as a snack or chop into oatmeal.",
            requiredEquipment = "None required"
        ),

        // 8. ELECTROLYTES & AID (4)
        EmergencyFoodEntry(
            id = "md-1",
            name = "Oral Rehydration Salts (ORS)",
            category = FoodCategory.MEDICAL_NUTRITION,
            description = "Balanced glucose and electrolyte sachets designed to help prevent dehydration.",
            storageInstructions = "Store unopened sachets in a dry first-aid pouch away from moisture.",
            shelfLifeCondition = "Check manufacturer packaging for condition; discard torn or damp packets.",
            preparationSteps = "Dissolve the full sachet in the exact volume of safe drinking water specified on the label.",
            requiredEquipment = "Measured clean water container, spoon"
        ),
        EmergencyFoodEntry(
            id = "md-2",
            name = "Multivitamin Tablets",
            category = FoodCategory.MEDICAL_NUTRITION,
            description = "Daily micronutrient supplement to help cover gaps during restricted emergency diets.",
            storageInstructions = "Keep tightly closed in original bottle in a cool, dry place out of children's reach.",
            shelfLifeCondition = "Store dry and follow label guidance; discard tablets that are cracked, sticky, or discolored.",
            preparationSteps = "Take with safe drinking water according to package directions.",
            requiredEquipment = "Clean drinking water"
        ),
        EmergencyFoodEntry(
            id = "md-3",
            name = "Glucose Tablets",
            category = FoodCategory.MEDICAL_NUTRITION,
            description = "Fast-acting carbohydrate tablets helpful for low energy or blood sugar support.",
            storageInstructions = "Keep tube tightly sealed in a cool, dry kit.",
            shelfLifeCondition = "Protected best from humidity and extreme heat; replace if package seal is broken.",
            preparationSteps = "Chew slowly as directed on the label.",
            requiredEquipment = "None required"
        ),
        EmergencyFoodEntry(
            id = "md-4",
            name = "Instant Herbal Tea Bags",
            category = FoodCategory.MEDICAL_NUTRITION,
            description = "Caffeine-free comforting beverage that encourages steady fluid intake during stress.",
            storageInstructions = "Keep in an airtight container away from strong odors and moisture.",
            shelfLifeCondition = "Safe long-term when kept dry; flavor fades slowly over time.",
            preparationSteps = "Steep bag in hot or cold clean water for several minutes before drinking.",
            requiredEquipment = "Cup, clean water (heat optional)"
        )
    )

    fun byCategory(category: FoodCategory): List<EmergencyFoodEntry> =
        entries.filter { it.category == category }
}
