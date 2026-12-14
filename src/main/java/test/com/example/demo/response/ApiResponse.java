package test.com.example.demo.response;

public record ApiResponse<T>(
		boolean success,
	    String message,
	    T data	)
{}
