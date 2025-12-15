package com.fit2081.assignment3.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Represents a user account seeded from the CSV on first launch.
 *
 * Holds contact info (User_ID, PhoneNumber), authentication
 * details (Name, Password), demographic data (Sex), and
 * all HEIFA nutrition scores for both male and female.
 *
 * **AI Declaration:**
 * This class and its @ColumnInfo mappings were generated
 * with AI assistance (ChatGPT) to faithfully mirror the CSV header fields.
 */
@Entity(tableName = "users")
data class User(
    @PrimaryKey
    @ColumnInfo(name = "User_ID")
    val userId       : String,

    @ColumnInfo(name = "PhoneNumber")
    val phoneNumber  : String,

    @ColumnInfo(name = "Name")
    var name         : String = "",

    @ColumnInfo(name = "Sex")
    val sex          : String,

    @ColumnInfo(name = "Password")
    var password     : String = "",

    @ColumnInfo(name = "HEIFAtotalscoreMale")
    val heifaTotalScoreMale             : Float,

    @ColumnInfo(name = "HEIFAtotalscoreFemale")
    val heifaTotalScoreFemale           : Float,

    @ColumnInfo(name = "DiscretionaryHEIFAscoreMale")
    val discretionaryHeifaScoreMale     : Float,

    @ColumnInfo(name = "DiscretionaryHEIFAscoreFemale")
    val discretionaryHeifaScoreFemale   : Float,

    @ColumnInfo(name = "Discretionaryservesize")
    val discretionaryServeSize          : Float,

    @ColumnInfo(name = "VegetablesHEIFAscoreMale")
    val vegetablesHeifaScoreMale        : Float,

    @ColumnInfo(name = "VegetablesHEIFAscoreFemale")
    val vegetablesHeifaScoreFemale      : Float,

    @ColumnInfo(name = "Vegetableswithlegumesallocatedservesize")
    val vegetablesWithLegumesServeSize  : Float,

    @ColumnInfo(name = "LegumesallocatedVegetables")
    val legumesAllocatedVegetables      : Float,

    @ColumnInfo(name = "Vegetablesvariationsscore")
    val vegetablesVariationScore        : Float,

    @ColumnInfo(name = "VegetablesCruciferous")
    val vegetablesCruciferous           : Float,

    @ColumnInfo(name = "VegetablesTuberandbulb")
    val vegetablesTuberAndBulb          : Float,

    @ColumnInfo(name = "VegetablesOther")
    val vegetablesOther                 : Float,

    @ColumnInfo(name = "Legumes")
    val legumes                         : Float,

    @ColumnInfo(name = "VegetablesGreen")
    val vegetablesGreen                 : Float,

    @ColumnInfo(name = "VegetablesRedandorange")
    val vegetablesRedAndOrange          : Float,

    @ColumnInfo(name = "FruitHEIFAscoreMale")
    val fruitHeifaScoreMale             : Float,

    @ColumnInfo(name = "FruitHEIFAscoreFemale")
    val fruitHeifaScoreFemale           : Float,

    @ColumnInfo(name = "Fruitservesize")
    val fruitServeSize                  : Float,

    @ColumnInfo(name = "Fruitvariationsscore")
    val fruitVariationScore             : Float,

    @ColumnInfo(name = "FruitPome")
    val fruitPome                       : Float,

    @ColumnInfo(name = "FruitTropicalandsubtropical")
    val fruitTropicalAndSubtropical     : Float,

    @ColumnInfo(name = "FruitBerry")
    val fruitBerry                      : Float,

    @ColumnInfo(name = "FruitStone")
    val fruitStone                      : Float,

    @ColumnInfo(name = "FruitCitrus")
    val fruitCitrus                     : Float,

    @ColumnInfo(name = "FruitOther")
    val fruitOther                      : Float,

    @ColumnInfo(name = "GrainsandcerealsHEIFAscoreMale")
    val grainsCerealsHeifaScoreMale     : Float,

    @ColumnInfo(name = "GrainsandcerealsHEIFAscoreFemale")
    val grainsCerealsHeifaScoreFemale   : Float,

    @ColumnInfo(name = "Grainsandcerealsservesize")
    val grainsCerealsServeSize          : Float,

    @ColumnInfo(name = "GrainsandcerealsNonwholegrains")
    val grainsCerealsNonWholeGrains     : Float,

    @ColumnInfo(name = "WholegrainsHEIFAscoreMale")
    val wholeGrainsHeifaScoreMale       : Float,

    @ColumnInfo(name = "WholegrainsHEIFAscoreFemale")
    val wholeGrainsHeifaScoreFemale     : Float,

    @ColumnInfo(name = "Wholegrainsservesize")
    val wholeGrainsServeSize            : Float,

    @ColumnInfo(name = "MeatandalternativesHEIFAscoreMale")
    val meatAlternativesHeifaScoreMale  : Float,

    @ColumnInfo(name = "MeatandalternativesHEIFAscoreFemale")
    val meatAlternativesHeifaScoreFemale: Float,

    @ColumnInfo(name = "Meatandalternativeswithlegumesallocatedservesize")
    val meatAlternativesWithLegumesServeSize: Float,

    @ColumnInfo(name = "LegumesallocatedMeatandalternatives")
    val legumesAllocatedMeatAlternatives: Float,

    @ColumnInfo(name = "DairyandalternativesHEIFAscoreMale")
    val dairyAlternativesHeifaScoreMale : Float,

    @ColumnInfo(name = "DairyandalternativesHEIFAscoreFemale")
    val dairyAlternativesHeifaScoreFemale: Float,

    @ColumnInfo(name = "Dairyandalternativesservesize")
    val dairyAlternativesServeSize      : Float,

    @ColumnInfo(name = "SodiumHEIFAscoreMale")
    val sodiumHeifaScoreMale            : Float,

    @ColumnInfo(name = "SodiumHEIFAscoreFemale")
    val sodiumHeifaScoreFemale          : Float,

    @ColumnInfo(name = "Sodiummgmilligrams")
    val sodiumMgMilligrams              : Float,

    @ColumnInfo(name = "AlcoholHEIFAscoreMale")
    val alcoholHeifaScoreMale           : Float,

    @ColumnInfo(name = "AlcoholHEIFAscoreFemale")
    val alcoholHeifaScoreFemale         : Float,

    @ColumnInfo(name = "Alcoholstandarddrinks")
    val alcoholStandardDrinks           : Float,

    @ColumnInfo(name = "WaterHEIFAscoreMale")
    val waterHeifaScoreMale             : Float,

    @ColumnInfo(name = "WaterHEIFAscoreFemale")
    val waterHeifaScoreFemale           : Float,

    @ColumnInfo(name = "Water")
    val water                           : Float,

    @ColumnInfo(name = "WaterTotalmL")
    val waterTotalMl                    : Float,

    @ColumnInfo(name = "BeverageTotalmL")
    val beverageTotalMl                 : Float,

    @ColumnInfo(name = "SugarHEIFAscoreMale")
    val sugarHeifaScoreMale             : Float,

    @ColumnInfo(name = "SugarHEIFAscoreFemale")
    val sugarHeifaScoreFemale           : Float,

    @ColumnInfo(name = "Sugar")
    val sugar                           : Float,

    @ColumnInfo(name = "SaturatedFatHEIFAscoreMale")
    val saturatedFatHeifaScoreMale      : Float,

    @ColumnInfo(name = "SaturatedFatHEIFAscoreFemale")
    val saturatedFatHeifaScoreFemale    : Float,

    @ColumnInfo(name = "SaturatedFat")
    val saturatedFat                   : Float,

    @ColumnInfo(name = "UnsaturatedFatHEIFAscoreMale")
    val unsaturatedFatHeifaScoreMale    : Float,

    @ColumnInfo(name = "UnsaturatedFatHEIFAscoreFemale")
    val unsaturatedFatHeifaScoreFemale  : Float,

    @ColumnInfo(name = "UnsaturatedFatservesize")
    val unsaturatedFatServeSize         : Float
)