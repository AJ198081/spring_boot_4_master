package dev.aj.design_patterns.behavioural.interpreter;

import lombok.extern.slf4j.Slf4j;

@SuppressWarnings("unused")
@Slf4j
public class MainClass {
    void main() {

        log.info("----- Interpreter Pattern -----");

        Expression expression = CommandParser.parse("join social/political");

        ChatContext context = new ChatContext("AJ");

        expression.interpret(context);

        Expression expression2 = CommandParser.parse("mute AJ");

        expression2.interpret(context);

    }
}
