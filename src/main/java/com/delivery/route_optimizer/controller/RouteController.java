package com.delivery.route_optimizer.controller;

import com.delivery.route_optimizer.dto.RouteRequest;
import com.delivery.route_optimizer.model.RoutePlan;
import com.delivery.route_optimizer.service.RouteService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/api/routes")
public class RouteController {

    private final RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    @PostMapping("/optimize")
    public RoutePlan optimize(@RequestBody RouteRequest request) {
        return routeService.optimize(
                request.getExecutive(),
                request.getOrders());
    }
}
