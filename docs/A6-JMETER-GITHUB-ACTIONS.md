# SCRUM-6: JMeter Performance Testing with GitHub Actions

Task A6 was completed using GitHub Actions as the CI/CD pipeline platform in place of Jenkins.

## Implementation Summary

- The JMeter test plan is stored at `perf/library-test.jmx`.
- The GitHub Actions workflow is stored at `.github/workflows/ci.yml`.
- The workflow includes a `Performance (JMeter)` job that runs automatically during CI/CD.
- The Spring Boot application is started from the packaged JAR before the JMeter test runs.
- JMeter generates an HTML performance report and GitHub Actions uploads it as the `jmeter-report` artifact.

## A6 Requirement Mapping

| Requirement | Implementation |
| --- | --- |
| Minimum 50 virtual users | Thread Group uses 50 threads |
| Ramp-up period of 10 seconds | Thread Group ramp-up is 10 seconds |
| Loop count of 5 | Loop Controller runs 5 loops |
| At least two HTTP endpoints | Tests `/` and `/api/books` |
| Response assertion for 200 OK | Each sampler validates HTTP response code `200` |
| CI/CD integration | GitHub Actions runs the JMeter job automatically |
| HTML report artifact | Workflow uploads `perf/report` as `jmeter-report` |

## Evidence to Capture

For the project report and presentation, capture screenshots of:

1. The GitHub Actions `CI/CD` workflow run.
2. The `Performance (JMeter)` job passing successfully.
3. The `jmeter-report` artifact in the workflow run.
4. The JMeter HTML report summary showing throughput, error rate, and average response time.
