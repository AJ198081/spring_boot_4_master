package dev.aj.spring_ai.controller;

import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route("/")
public class LandingPage extends VerticalLayout {

    public LandingPage() {
        Span span = new Span("Contact Us");

        HorizontalLayout horizontalLayout = new HorizontalLayout();
        horizontalLayout.setWidth("100%");
        horizontalLayout.setSpacing(true);
        horizontalLayout.setMargin(true);
        horizontalLayout.setPadding(true);
        horizontalLayout.add(span);

        horizontalLayout.add(new Span("Welcome to Spring Ai."));

        add(("Landing page"));
        add(horizontalLayout);

        add("Page coming very shortly");

    }

}
