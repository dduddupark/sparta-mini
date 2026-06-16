package com.example.sparta_mini

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.boot.web.server.servlet.context.ServletComponentScan

@ServletComponentScan
@SpringBootApplication
class SpartaMiniApplication

fun main(args: Array<String>) {
	runApplication<SpartaMiniApplication>(*args)
}
