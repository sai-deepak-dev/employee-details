
#!/data/data/com.termux/files/usr/bin/bash

# Keep Termux session alive
termux-wake-lock

# Check if MariaDB is running
if ! pgrep -x "mysqld" > /dev/null; then
    echo "Starting MariaDB..."
    nohup mysqld_safe > ~/mysqld.log 2>&1 &
    sleep 5   # give DB some time to start
else
    echo "MariaDB is already running."
fi

# Run Spring Boot project in current folder
if [ -f "pom.xml" ]; then
    echo "Starting Spring Boot project..."
    mvn spring-boot:run
else
    echo "No Spring Boot project detected in this folder."
fi



