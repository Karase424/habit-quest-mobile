package com.example.habitquestmobile;

import java.util.List;
import java.util.Map;
import retrofit2.Call;
import retrofit2.http.*;

public interface ApiService {
    @GET("api/routines/today")
    Call<List<RoutineModel>> getTodayRoutines(@Query("userId") Long userId);

    @POST("api/routines/{id}/complete")
    Call<Map<String, String>> completeRoutine(@Path("id") Long routineId);

    @GET("api/profile")
    Call<ProfileModel> getProfile(@Query("userId") Long userId);

    @POST("api/routines")
    Call<RoutineModel> createRoutine(@Query("userId") Long userId, @Body Map<String, String> body);

}
