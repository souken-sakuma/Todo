package com.example.demo.controller;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;

@Controller
public class TaskController {
	
	private final TaskRepository taskRepository;

	public TaskController(TaskRepository taskRepository) {
	    this.taskRepository = taskRepository;
	}
	
	//ホーム画面の表示//
	@GetMapping("/")
	public String home() {
	return "home";
		}

	//タスク一覧の表示//
	@GetMapping("/tasks")
	public String index(Model model) {
		model.addAttribute("tasks", taskRepository.findAll());;
	return "tasks/list";
		}
	
	//完了済みタスク一覧の表示//
	@GetMapping("/tasks/completed")
	public String completedTasks(Model model) {
	    model.addAttribute("tasks", taskRepository.findByStatus(1));
	    return "tasks/completedtask"; 
	}

	
	//タスク新規作成の表示//
	@GetMapping("/tasks/create")
	public String create (Model model) {
		model.addAttribute("task", new Task());
	return "tasks/form";
	}
	
	//タスク作成後の処理//
	@PostMapping("/tasks")
	public String store(@ModelAttribute Task task) {
	    taskRepository.save(task);
	    return "redirect:/tasks";
	}
	
	//タスク編集処理//
		@GetMapping("/tasks/edit/{id}")
		public String edit(@PathVariable Long id, Model model) {
			Task task = taskRepository.findById(id).orElseThrow();
			model.addAttribute("task", task);
			return "tasks/form";
		}
		
		//タスク編集したものを保存し、リストに戻る//
		@PostMapping("/tasks/update")
		public String update(@ModelAttribute Task task) {
		    taskRepository.save(task);
		    return "redirect:/tasks";
		}
		
		//タスク削除処理//
		@GetMapping("/tasks/delete/{id}")
		public String delete(@PathVariable Long id) {
			taskRepository.deleteById(id);
		    return "redirect:/tasks";
		}
				
		//タスクのステータス切替処理//
		@GetMapping("/tasks/toggle/{id}")
		public String swhichStatus(@PathVariable Long id, HttpServletRequest request) {
			Task task = taskRepository.findById(id).orElseThrow();
			task.setStatus(task.getStatus() == 0 ? 1 : 0);
			taskRepository.save(task);
		    return "redirect:"+ request.getHeader("Referer");
		    }
}
