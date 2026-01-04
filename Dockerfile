FROM tomcat:9.0-jdk11
# Remove default webapps
RUN rm -rf /usr/local/tomcat/webapps/*
# Copy built WAR (Render will run `docker build` after `mvn package`)
COPY target/pollsbyclaude.war /usr/local/tomcat/webapps/pollsbyclaude.war
EXPOSE 8080
CMD ["catalina.sh", "run"]
