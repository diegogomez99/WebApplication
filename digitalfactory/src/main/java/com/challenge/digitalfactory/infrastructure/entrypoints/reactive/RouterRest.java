package com.challenge.digitalfactory.infrastructure.entrypoints.reactive;

import com.challenge.digitalfactory.infrastructure.entrypoints.reactive.handler.CreateStudentHandler;
import com.challenge.digitalfactory.infrastructure.entrypoints.reactive.handler.GetStudentHandler;
import com.challenge.digitalfactory.util.Constants;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    public RouterFunction<ServerResponse> routerFunction(CreateStudentHandler createStudentHandler,
                                                         GetStudentHandler getStudentHandler) {
        return route(POST(Constants.Endpoints.STUDENTS), createStudentHandler::saveStudent)
                .andRoute(GET(Constants.Endpoints.GET_STUDENTS), getStudentHandler::getStudents);
    }

}
