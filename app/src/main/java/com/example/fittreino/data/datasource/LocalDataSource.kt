package com.example.fittreino.data.datasource

import com.example.fittreino.data.HelderViniciusMealEntity
import com.example.fittreino.data.HelderViniciusMealDao
import com.example.fittreino.data.LuizEdsonWorkoutDao
import com.example.fittreino.data.LuizEdsonWorkoutEntity

class LocalDataSource(
    private val helderDao: HelderViniciusMealDao,
    private val luizDao: LuizEdsonWorkoutDao
) {
    suspend fun getHelderMeals(): List<HelderViniciusMealEntity> = helderDao.getAll()

    suspend fun seedHelderMealsIfEmpty() {
        if (helderDao.count() == 0) {
            helderDao.insertAll(
                listOf(
                    HelderViniciusMealEntity(name = "Salada de Frango", mealType = "Almoço", calories = "420 kcal"),
                    HelderViniciusMealEntity(name = "Omelete com Vegetais", mealType = "Café da manhã", calories = "310 kcal"),
                    HelderViniciusMealEntity(name = "Iogurte com Granola", mealType = "Lanche", calories = "260 kcal")
                )
            )
        }
    }

    suspend fun getLuizWorkouts(): List<LuizEdsonWorkoutEntity> = luizDao.getAll()

    suspend fun seedLuizWorkoutsIfEmpty() {
        if (luizDao.count() == 0) {
            luizDao.insertAll(
                listOf(
                    LuizEdsonWorkoutEntity(name = "Supino Ajustado", muscleGroup = "Peito", duration = "35 min"),
                    LuizEdsonWorkoutEntity(name = "Remada Curvada", muscleGroup = "Costas", duration = "30 min"),
                    LuizEdsonWorkoutEntity(name = "Agachamento Livre", muscleGroup = "Pernas", duration = "40 min")
                )
            )
        }
    }
}
