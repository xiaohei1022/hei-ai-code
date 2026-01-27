// 任务管理应用
class TaskManager {
    constructor() {
        this.tasks = JSON.parse(localStorage.getItem('tasks')) || [];
        this.taskInput = document.getElementById('taskInput');
        this.addTaskBtn = document.getElementById('addTaskBtn');
        this.tasksContainer = document.getElementById('tasksContainer');
        this.taskCount = document.getElementById('taskCount');
        
        this.init();
    }
    
    init() {
        // 绑定事件监听器
        this.addTaskBtn.addEventListener('click', () => this.addTask());
        this.taskInput.addEventListener('keypress', (e) => {
            if (e.key === 'Enter') {
                this.addTask();
            }
        });
        
        // 初始渲染
        this.renderTasks();
        this.updateTaskCount();
    }
    
    addTask() {
        const taskText = this.taskInput.value.trim();
        
        if (taskText === '') {
            this.showMessage('请输入任务内容！', 'error');
            return;
        }
        
        const newTask = {
            id: Date.now(),
            text: taskText,
            completed: false,
            createdAt: new Date().toISOString()
        };
        
        this.tasks.unshift(newTask);
        this.saveTasks();
        this.renderTasks();
        this.updateTaskCount();
        
        // 清空输入框
        this.taskInput.value = '';
        this.showMessage('任务添加成功！', 'success');
    }
    
    deleteTask(taskId) {
        if (confirm('确定要删除这个任务吗？')) {
            this.tasks = this.tasks.filter(task => task.id !== taskId);
            this.saveTasks();
            this.renderTasks();
            this.updateTaskCount();
            this.showMessage('任务已删除！', 'success');
        }
    }
    
    toggleTaskCompletion(taskId) {
        this.tasks = this.tasks.map(task => {
            if (task.id === taskId) {
                return { ...task, completed: !task.completed };
            }
            return task;
        });
        
        this.saveTasks();
        this.renderTasks();
        this.updateTaskCount();
    }
    
    renderTasks() {
        if (this.tasks.length === 0) {
            this.tasksContainer.innerHTML = `
                <div class="empty-state">
                    <p>📝 还没有任何任务</p>
                    <p>添加您的第一个任务开始记录吧！</p>
                </div>
            `;
            return;
        }
        
        this.tasksContainer.innerHTML = this.tasks.map(task => `
            <div class="task-item ${task.completed ? 'completed' : ''}">
                <input 
                    type="checkbox" 
                    class="task-checkbox" 
                    ${task.completed ? 'checked' : ''}
                    onchange="taskManager.toggleTaskCompletion(${task.id})"
                >
                <span class="task-text">${this.escapeHtml(task.text)}</span>
                <div class="task-actions">
                    <button 
                        class="delete-btn" 
                        onclick="taskManager.deleteTask(${task.id})"
                    >
                        删除
                    </button>
                </div>
            </div>
        `).join('');
    }
    
    updateTaskCount() {
        const totalTasks = this.tasks.length;
        const completedTasks = this.tasks.filter(task => task.completed).length;
        this.taskCount.textContent = `${completedTasks} / ${totalTasks} 个任务已完成`;
    }
    
    saveTasks() {
        localStorage.setItem('tasks', JSON.stringify(this.tasks));
    }
    
    showMessage(message, type) {
        // 创建消息元素
        const messageEl = document.createElement('div');
        messageEl.textContent = message;
        messageEl.style.cssText = `
            position: fixed;
            top: 20px;
            right: 20px;
            padding: 12px 20px;
            border-radius: 5px;
            color: white;
            font-weight: 500;
            z-index: 1000;
            transform: translateX(100%);
            transition: transform 0.3s ease;
            ${type === 'success' ? 'background: #28a745;' : 'background: #dc3545;'}
        `;
        
        document.body.appendChild(messageEl);
        
        // 显示动画
        setTimeout(() => {
            messageEl.style.transform = 'translateX(0)';
        }, 100);
        
        // 自动隐藏
        setTimeout(() => {
            messageEl.style.transform = 'translateX(100%)';
            setTimeout(() => {
                if (messageEl.parentNode) {
                    messageEl.parentNode.removeChild(messageEl);
                }
            }, 300);
        }, 3000);
    }
    
    escapeHtml(text) {
        const div = document.createElement('div');
        div.textContent = text;
        return div.innerHTML;
    }
}

// 页面加载完成后初始化应用
let taskManager;

document.addEventListener('DOMContentLoaded', () => {
    taskManager = new TaskManager();
});

// 添加一些示例任务的函数（可选）
function addSampleTasks() {
    const sampleTasks = [
        '完成项目文档',
        '回复重要邮件',
        '学习新的前端技术',
        '准备会议材料',
        '锻炼身体'
    ];
    
    sampleTasks.forEach(task => {
        const taskInput = document.getElementById('taskInput');
        taskInput.value = task;
        taskManager.addTask();
    });
}

// 如果需要添加示例任务，可以在控制台运行：addSampleTasks()