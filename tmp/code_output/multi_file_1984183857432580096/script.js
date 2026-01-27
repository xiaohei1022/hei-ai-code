// 任务管理应用
document.addEventListener('DOMContentLoaded', function() {
    // DOM元素
    const taskForm = document.getElementById('taskForm');
    const taskInput = document.getElementById('taskInput');
    const taskList = document.getElementById('taskList');
    const emptyState = document.getElementById('emptyState');
    const filterButtons = document.querySelectorAll('.filter-btn');
    const totalCountElement = document.getElementById('totalCount');
    const completedCountElement = document.getElementById('completedCount');
    
    // 任务数组
    let tasks = JSON.parse(localStorage.getItem('tasks')) || [];
    let currentFilter = 'all';
    
    // 初始化应用
    function init() {
        renderTasks();
        updateTaskCounters();
        setupEventListeners();
    }
    
    // 设置事件监听器
    function setupEventListeners() {
        // 表单提交事件
        taskForm.addEventListener('submit', function(e) {
            e.preventDefault();
            addTask();
        });
        
        // 筛选按钮点击事件
        filterButtons.forEach(button => {
            button.addEventListener('click', function() {
                // 更新活动按钮
                filterButtons.forEach(btn => btn.classList.remove('active'));
                this.classList.add('active');
                
                // 更新筛选器并重新渲染
                currentFilter = this.dataset.filter;
                renderTasks();
            });
        });
    }
    
    // 添加新任务
    function addTask() {
        const text = taskInput.value.trim();
        
        if (text) {
            const newTask = {
                id: Date.now(),
                text: text,
                completed: false,
                createdAt: new Date().toISOString()
            };
            
            tasks.push(newTask);
            saveTasks();
            renderTasks();
            updateTaskCounters();
            
            // 清空输入框
            taskInput.value = '';
        }
    }
    
    // 删除任务
    function deleteTask(id) {
        tasks = tasks.filter(task => task.id !== id);
        saveTasks();
        renderTasks();
        updateTaskCounters();
    }
    
    // 切换任务完成状态
    function toggleTaskCompletion(id) {
        tasks = tasks.map(task => {
            if (task.id === id) {
                return { ...task, completed: !task.completed };
            }
            return task;
        });
        
        saveTasks();
        renderTasks();
        updateTaskCounters();
    }
    
    // 编辑任务
    function editTask(id, newText) {
        tasks = tasks.map(task => {
            if (task.id === id) {
                return { ...task, text: newText };
            }
            return task;
        });
        
        saveTasks();
        renderTasks();
    }
    
    // 保存任务到本地存储
    function saveTasks() {
        localStorage.setItem('tasks', JSON.stringify(tasks));
    }
    
    // 渲染任务列表
    function renderTasks() {
        // 清空当前列表
        taskList.innerHTML = '';
        
        // 根据筛选器过滤任务
        let filteredTasks = tasks;
        if (currentFilter === 'pending') {
            filteredTasks = tasks.filter(task => !task.completed);
        } else if (currentFilter === 'completed') {
            filteredTasks = tasks.filter(task => task.completed);
        }
        
        // 显示/隐藏空状态
        if (filteredTasks.length === 0) {
            emptyState.classList.remove('hidden');
        } else {
            emptyState.classList.add('hidden');
        }
        
        // 渲染任务
        filteredTasks.forEach(task => {
            const taskItem = createTaskElement(task);
            taskList.appendChild(taskItem);
        });
    }
    
    // 创建任务元素
    function createTaskElement(task) {
        const li = document.createElement('li');
        li.className = 'task-item';
        li.dataset.id = task.id;
        
        // 复选框
        const checkbox = document.createElement('input');
        checkbox.type = 'checkbox';
        checkbox.className = 'task-checkbox';
        checkbox.checked = task.completed;
        checkbox.addEventListener('change', () => toggleTaskCompletion(task.id));
        
        // 任务文本
        const taskText = document.createElement('span');
        taskText.className = `task-text ${task.completed ? 'completed' : ''}`;
        taskText.textContent = task.text;
        
        // 编辑按钮
        const editBtn = document.createElement('button');
        editBtn.className = 'edit-btn';
        editBtn.innerHTML = '✏️';
        editBtn.title = '编辑任务';
        editBtn.addEventListener('click', () => {
            const newText = prompt('编辑任务:', task.text);
            if (newText !== null && newText.trim() !== '') {
                editTask(task.id, newText.trim());
            }
        });
        
        // 删除按钮
        const deleteBtn = document.createElement('button');
        deleteBtn.className = 'delete-btn';
        deleteBtn.innerHTML = '🗑️';
        deleteBtn.title = '删除任务';
        deleteBtn.addEventListener('click', () => {
            if (confirm('确定要删除这个任务吗？')) {
                deleteTask(task.id);
            }
        });
        
        // 操作按钮容器
        const actionsDiv = document.createElement('div');
        actionsDiv.className = 'task-actions';
        actionsDiv.appendChild(editBtn);
        actionsDiv.appendChild(deleteBtn);
        
        // 组装元素
        li.appendChild(checkbox);
        li.appendChild(taskText);
        li.appendChild(actionsDiv);
        
        return li;
    }
    
    // 更新任务计数器
    function updateTaskCounters() {
        const total = tasks.length;
        const completed = tasks.filter(task => task.completed).length;
        
        totalCountElement.textContent = total;
        completedCountElement.textContent = completed;
    }
    
    // 初始化应用
    init();
});