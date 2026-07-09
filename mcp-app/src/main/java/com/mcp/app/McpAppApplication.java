package com.mcp.app;

import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class McpAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(McpAppApplication.class, args);
	}


	@Bean
	public List<ToolCallback> tools(ZestPriceCaseMgmtService priceCaseMgmtService){
		return List.of(ToolCallbacks.from(priceCaseMgmtService));
	}

/*	@Bean
	ApplicationRunner runner(ApplicationContext context) {

		return args -> {

			System.out.println("========== MCP Beans ==========");

			Arrays.stream(context.getBeanDefinitionNames())
					.filter(n -> n.toLowerCase().contains("mcp"))
					.sorted()
					.forEach(System.out::println);

			System.out.println("===============================");
		};
	}*/
}
